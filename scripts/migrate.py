#!/usr/bin/env python3
"""Convert the old Drupal 7 content (from the database dump) into Jekyll pages.

Reads backup/db/drupal.sql.gz (git-ignored) and writes generated pages to
_pages/ and _work/ following docs/content-map.md. Re-runnable: it only
overwrites files it generated (marked `generated: true`). Hand-written pages
(home, about, contact, hubs, dev-degree placeholder) are never touched.

Bodies are converted to Markdown with pandoc; internal links are
rewritten to the new URLs and old URLs become redirect_from entries.
"""
import os, re, sys, html, datetime, urllib.parse, glob, subprocess, shutil
sys.path.insert(0, os.path.dirname(__file__))
import dbparse as d

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
nodes = {n["nid"]: n for n in d.tbl("node")}
bodies = {b["entity_id"]: (b["body_value"] or "") for b in d.tbl("field_data_body")}
alias = {a["source"][5:]: a["alias"] for a in d.tbl("url_alias") if a["source"].startswith("node/")}

# ---------------------------------------------------------------- page spec
# Each page: dest URL, title, kind ("work" collection or "page"), and parts:
#   ("main", nid)             body, no heading
#   ("sec", nid, "Heading")   h2 section (heading None = node title)
#   ("entries", "Heading", [nids])  dated news items under an h2
PAGES = [
 # ---- Work case studies
 dict(dest="/work/grams-house/", kind="work", title="Gram's House: A Game for Girls and Computer Science", order=1, featured=True,
      parts=[("main","50"),("entries","Updates",["52","55","88"])]),
 dict(dest="/work/mini-course/", kind="work", title="Computer Science and Games: Just for Girls!", order=2, featured=True,
      parts=[("main","41"),("sec","29","Teaching the mini-course")]),
 dict(dest="/work/processing-workshops/", kind="work", title="One-Day Programming Workshops Using Processing", order=3, featured=True,
      parts=[("main","78"),("sec","70","Workshop materials")]),
 dict(dest="/work/learn-python/", kind="work", title="Learn to Program With Python", order=4,
      parts=[("main","86"),("sec","85","Lesson materials")]),
 dict(dest="/work/outreach-workshops/", kind="work", title="Outreach Workshops", order=5,
      parts=[("main","34"),("sec","62",None),("entries","Updates",["63","79"])]),
 dict(dest="/work/intro-computational-thinking/", kind="work", title="Introduction to Computational Thinking for Arts and Social Science Students", order=6,
      parts=[("main","89"),("sec","28","Teaching the course"),
             ("raw","<h2>Earlier versions</h2>\n<ul><li><a href=\"/archive/intro-for-arts-2010/\">Summer 2010 version</a></li>\n<li><a href=\"/archive/intro-for-arts-2011/\">Summer 2011 version</a></li></ul>")]),
 dict(dest="/work/cs1-cs2/", kind="work", title="Introduction to Computer Science I and II", order=7,
      parts=[("main","35"),("sec","94","CS1"),("sec","91","CS2")]),
 dict(dest="/work/cu-there/", kind="work", title="CU There: A QR-Code Campus Journey", order=8,
      parts=[("main","75"),("sec","82","Version 2")]),
 # ---- Experience
 dict(dest="/experience/", kind="page", title="Experience",
      parts=[("main","14"),("sec","21",None),("sec","22",None),("sec","16","Technical skills"),
             ("entries","Later career",["97"]),
             ("raw","<h2>Earlier technical projects</h2>\n<p>Course-era software projects are collected under <a href=\"/experience/projects/\">Selected projects</a>.</p>")]),
 dict(dest="/experience/projects/", kind="page", title="Selected Projects", parts=[("main","17")]),
 dict(dest="/experience/projects/eps/", kind="page", title=None, parts=[("main","15")]),
 dict(dest="/experience/projects/bms/", kind="page", title=None, parts=[("main","18")]),
 dict(dest="/experience/projects/streetsom/", kind="page", title=None, parts=[("main","19")]),
 dict(dest="/experience/projects/3dslice/", kind="page", title=None, parts=[("main","26")]),
 # ---- Academic
 dict(dest="/academic/research/", kind="page", title="Research",
      parts=[("main","1"),("sec","51","Current projects"),("sec","44","Past projects"),("entries","News",["93","74"])]),
 dict(dest="/academic/research/cognitivear/", kind="page", title=None, parts=[("main","56"),("entries","News",["68"])]),
 dict(dest="/academic/research/nonlinear-story/", kind="page", title=None, parts=[("main","61"),("entries","News",["92"])]),
 dict(dest="/academic/research/storycsed/", kind="page", title=None, parts=[("main","72")]),
 dict(dest="/academic/research/emergentstories/", kind="page", title=None, parts=[("main","83")]),
 dict(dest="/academic/research/panoramas/", kind="page", title=None, parts=[("main","45")]),
 dict(dest="/academic/research/fingerprint/", kind="page", title=None, parts=[("main","46")]),
 dict(dest="/academic/research/suffixarrays/", kind="page", title=None, parts=[("main","47")]),
 dict(dest="/academic/research/graphics-applets/", kind="page", title=None, parts=[("main","57")]),
 dict(dest="/academic/publications/", kind="page", title="Publications and Talks",
      parts=[("main","36"),("sec","96","Speaking"),("entries","Talk announcements",["71","73","95","80","100","101"])]),
 dict(dest="/academic/teaching/", kind="page", title="Teaching",
      parts=[("main","2"),("sec","27",None),("sec","23",None),("sec","24",None),("sec","90",None),
             ("entries","News",["81"]),("sec","33",None),
             ("raw","<h2>More</h2>\n<ul><li><a href=\"/academic/teaching/philosophy/\">Teaching philosophy</a></li>\n<li><a href=\"/academic/teaching/feedback/\">Feedback from students and participants</a></li>\n<li>Course and workshop design: see <a href=\"/work/\">Work</a></li></ul>")]),
 dict(dest="/academic/teaching/philosophy/", kind="page", title=None, parts=[("main","39")]),
 dict(dest="/academic/teaching/feedback/", kind="page", title=None, parts=[("main","42")]),
 dict(dest="/academic/recognition/", kind="page", title="Recognition",
      parts=[("main","8"),("sec","25","Media attention"),
             ("entries","News",["43","49","53","54","58","65","66","67","84","87","98","99"])]),
 dict(dest="/academic/community/", kind="page", title="Community Involvement",
      parts=[("main","4"),("sec","30",None),("sec","32",None),("sec","31",None)]),
 dict(dest="/creative/", kind="page", title="Creative", parts=[("main","10"),("entries","News",["38","59"])]),
 # ---- Archive
 dict(dest="/archive/intro-for-arts-2010/", kind="page", title=None, parts=[("main","40")]),
 dict(dest="/archive/intro-for-arts-2011/", kind="page", title=None, parts=[("main","60")]),
 dict(dest="/archive/previous-teaching-philosophy/", kind="page", title=None, parts=[("main","64")]),
]
SUMMARY_OVERRIDE = {
 "/work/cs1-cs2/": "Design of the first two programming courses for computer science majors, including calendar descriptions, goals and structure.",
 "/work/processing-workshops/": "One-day workshops that teach beginners programming concepts through interactive art with Processing.",
}
# nodes that redirect somewhere without being rendered
EXTRA_REDIRECTS = {"69": "/work/processing-workshops/", "20": "/experience/", "11": "/", "13": "/", "37": "/", "48": "/academic/research/"}
# nodes dropped from the body but whose URLs are redirected (list of link-only pages etc.) -> handled in EXTRA_REDIRECTS

# ----------------------------------------------------------------- url maps
node_dest = {}   # nid -> primary destination url
for p in PAGES:
    for part in p["parts"]:
        if part[0] in ("main","sec"): ids=[part[1]]
        elif part[0]=="entries": ids=part[2]
        else: continue
        for i in ids: node_dest.setdefault(i, p["dest"])
for i,dst in EXTRA_REDIRECTS.items(): node_dest.setdefault(i, dst)
# node 27 and 16 split / skip: ensure every node has a destination
missing = [i for i in nodes if i not in node_dest]
assert not missing, f"nodes without destination: {missing}"
node_dest["27"] = "/academic/teaching/"; node_dest["16"] = "/experience/"
alias_dest = {"/"+a: node_dest[n] for n,a in alias.items() if n in node_dest}
alias_dest["/"] = "/"
alias_dest["/contact"] = "/contact/"
alias_dest["/about"] = "/about/"

def real_paths():
    """URL paths that already exist as static folders/files (redirects must not shadow them)."""
    s=set()
    base=os.path.join(ROOT,"backup","site-files")
    for dd in ("gocodegirl","processing","mini-course","thesis","images"):
        for r,ds,fs in os.walk(os.path.join(base,dd)):
            rel="/"+os.path.relpath(r,base)
            s.add(rel); s.add(rel+"/")
    return s
REAL = real_paths()
NEW_URLS = {p["dest"] for p in PAGES} | {"/work/","/academic/","/about/","/contact/","/","/archive/","/work/dev-degree/","/experience/"}

unresolved = []
def norm(path):
    path = path.rstrip("/")
    return path if path.startswith("/") else "/"+path

def rewrite_url(u, page_alias):
    u = u.strip()
    if not u or u.startswith(("#","mailto:","tel:","javascript:")): return u
    m = re.match(r"https?://(?:www\.)?gailcarmichael\.com(/.*)?$", u, re.I)
    if m: u = m.group(1) or "/"
    elif re.match(r"[a-z][a-z0-9+.-]*:", u, re.I) or u.startswith("//"): return u   # external
    frag = ""
    if "#" in u: u, frag = u.split("#",1); frag="#"+frag
    pathpart = u.split("?")[0]
    cands = []
    if pathpart.startswith("/"): cands.append(norm(pathpart))
    else:
        cands.append(norm(pathpart))                                              # root-relative reading
        base = "/" + (page_alias or "") if page_alias else "/"
        cands.append(norm(urllib.parse.urljoin(base if base.endswith("/") else base.rsplit("/",1)[0]+"/", pathpart)))
        cands.append(norm(urllib.parse.urljoin(base+"/", pathpart)))
    for c in cands:
        if c in alias_dest: return alias_dest[c]+frag
        m = re.match(r"/node/(\d+)$", c)
        if m and m.group(1) in node_dest: return node_dest[m.group(1)]+frag
    STATIC=("/gocodegirl","/processing","/mini-course","/thesis","/images","/sites/")
    for c in cands:
        if c.startswith(STATIC): return c.rstrip("/")+("/" if "." not in c.rsplit("/",1)[-1] else "")+frag
    c = cands[0]
    if c.startswith("/sites/default/files") or c.startswith(("/gocodegirl","/processing","/mini-course","/thesis","/images","/sites/")): return c + (("?"+u.split("?",1)[1]) if "?" in u else "") + frag
    if not pathpart.startswith("/") and "." in pathpart.rsplit("/",1)[-1] and not pathpart.endswith(".html"): return u+frag  # relative file: leave
    unresolved.append((page_alias, u)); return u+frag

def fix_body(h, page_alias, demote):
    h = h.replace("\r\n","\n")
    h = re.sub(r'(href|src)\s*=\s*"([^"]*)"', lambda m: f'{m.group(1)}="{rewrite_url(m.group(2), page_alias)}"', h)
    h = re.sub(r'(<img\b[^>]*?)\sstyle="[^"]*"', r"\1", h)           # let CSS size images
    h = re.sub(r"<(/?)h([1-6])", lambda m: f"<{m.group(1)}h{min(max(int(m.group(2))+demote,2),6)}", h)
    return h.strip()

PANDOC = shutil.which("pandoc")
def to_md(h):
    """HTML fragment -> kramdown-friendly Markdown via pandoc (falls back to raw HTML)."""
    if not PANDOC or not h.strip(): return h
    md = subprocess.run([PANDOC,"-f","html-native_divs-native_spans","-t","gfm-raw_html+pipe_tables","--wrap=none"],
                        input=h, capture_output=True, text=True, check=True).stdout
    md = re.sub(r"\\\n", "  \n", md)          # hard line breaks: backslash -> two spaces (kramdown)
    md = md.replace("\u00a0"," ")
    return md.strip()

def text_of(h): return html.unescape(re.sub(r"\s+"," ",re.sub(r"<[^>]+>"," ",h))).strip()
def nid_alias(n): return alias.get(n)
def yml(s): return '"' + s.replace("\\","\\\\").replace('"','\\"') + '"'
def datestr(n): return datetime.datetime.fromtimestamp(int(nodes[n]["created"])).strftime("%B %-d, %Y")
def dateiso(n): return datetime.datetime.fromtimestamp(int(nodes[n]["created"])).strftime("%Y-%m-%d")

def render(page):
    out=[]; first_alias=None; srcs=[]
    main_alias = None
    for part in page["parts"]:
        if part[0] in ("main","sec"): srcs.append(part[1])
        elif part[0]=="entries": srcs += part[2]
    for part in page["parts"]:
        kind=part[0]
        if kind=="main":
            n=part[1]; out.append(to_md(fix_body(bodies.get(n,""), nid_alias(n), 0)))
        elif kind=="sec":
            n,head=part[1],part[2]; head = head or html.unescape(nodes[n]["title"])
            out.append(f"## {head}\n\n"+to_md(fix_body(bodies.get(n,""), nid_alias(n), 1)))
        elif kind=="entries":
            head,ids=part[1],part[2]
            ids=sorted(ids,key=lambda i:int(nodes[i]["created"]),reverse=True)
            ents=[f"## {head}"]
            for n in ids:
                ents.append(f'<article class="entry" markdown="1">\n\n### {html.unescape(nodes[n]["title"])}\n\n<p class="meta"><time datetime="{dateiso(n)}">{datestr(n)}</time></p>\n\n'+to_md(fix_body(bodies.get(n,""), nid_alias(n), 2))+"\n\n</article>")
            out.append("\n\n".join(ents))
        elif kind=="raw": out.append(to_md(part[1]))
    return "\n\n".join(x for x in out if x.strip()), srcs

def redirects_for(page, srcs):
    r=[]
    for n in srcs:
        for old in ([f"/{alias[n]}"] if n in alias else []) + [f"/node/{n}"]:
            old=norm(old)
            if old+"/"==page["dest"] or old in REAL or old+"/" in REAL or old+"/" in NEW_URLS: continue
            if node_dest.get(n)!=page["dest"] and n!=srcs[0]: pass
            r.append(old+"/")
    return sorted(set(r))

def write(page):
    body, srcs = render(page)
    title = page["title"] or html.unescape(nodes[srcs[0]]["title"])
    summ = ""
    summ = ""
    for para in re.split(r"\n\s*\n", body):
        para = para.strip()
        if not para or para[0] in "#-*>|<!" : continue
        t = re.sub(r"\[([^\]]*)\]\([^)]*\)", r"\1", para)       # [text](url) -> text
        t = re.sub(r"[*_`\\]", "", re.sub(r"\s+", " ", t)).strip()
        if len(t) > 30:
            summ = t if len(t) <= 220 else t[:220].rsplit(" ",1)[0] + "…"
            break
    summ = SUMMARY_OVERRIDE.get(page["dest"], summ)
    fm = ["---", f"title: {yml(title)}", f"permalink: {page['dest']}"]
    if page["kind"]=="work":
        fm += [f"layout: case-study", f"order: {page['order']}", f"featured: {'true' if page.get('featured') else 'false'}", f"summary: {yml(summ)}"]
    rd = redirects_for(page, srcs)
    if rd: fm += ["redirect_from:"] + [f"  - {x}" for x in rd]
    fm += ["generated: true", "source_nodes: [" + ", ".join(srcs) + "]", "---", ""]
    if page["kind"]=="work":
        fname = os.path.join(ROOT,"_work", page["dest"].strip("/").split("/",1)[1].strip("/")+".md")
    else:
        fname = os.path.join(ROOT,"_pages", page["dest"].strip("/")+".md")
    os.makedirs(os.path.dirname(fname),exist_ok=True)
    open(fname,"w").write("\n".join(fm)+body+"\n")
    return fname

# ---------------------------------------------------------------- run
# remove previously generated files only
for f in glob.glob(os.path.join(ROOT,"_pages","**","*.md"),recursive=True)+glob.glob(os.path.join(ROOT,"_work","*.md")):
    if "generated: true" in open(f).read(2000): os.remove(f)

written=[write(p) for p in PAGES]

# redirects for nodes that are not rendered into a page of their own
rd_pages={}
for n,dst in EXTRA_REDIRECTS.items():
    for old in ([f"/{alias[n]}"] if n in alias else [])+[f"/node/{n}"]:
        old=norm(old)
        if old in REAL or old+"/" in REAL or old+"/" in NEW_URLS or old+"/"==dst: continue
        rd_pages.setdefault(dst,[]).append(old+"/")
# node 27 / 20 aliases: also redirect (their content is split/dropped)
for n in ("27","16"):
    for old in ([f"/{alias[n]}"] if n in alias else []):
        old=norm(old)
        if old+"/" in NEW_URLS: continue
        rd_pages.setdefault(node_dest[n],[]).append(old+"/")
# alias-only redirect stubs (jekyll-redirect-from supports redirect_to on a page)
os.makedirs(os.path.join(ROOT,"_pages","redirects"),exist_ok=True)
stubs=0
for dst,olds in rd_pages.items():
    for old in sorted(set(olds)):
        fn=os.path.join(ROOT,"_pages","redirects",old.strip("/").replace("/","__")+".md")
        open(fn,"w").write(f"---\npermalink: {old}\nredirect_to: {dst}\ngenerated: true\nsitemap: false\n---\n"); stubs+=1

print(f"wrote {len(written)} pages, {stubs} redirect stubs")
seen=set();
for pa,u in unresolved:
    if (pa,u) in seen: continue
    seen.add((pa,u)); print("UNRESOLVED link on", pa, "->", u)
