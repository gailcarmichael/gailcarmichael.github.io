#!/usr/bin/env python3
"""Flag likely missing Oxford commas ("A, B and C") in the site's own prose.

Skips blockquotes (other people's words), citation-style lines, code, front matter and URLs.
Third-party words are never checked: blockquotes, quoted lines and the Feedback page (participants' own comments).
Usage: python3 scripts/check_style.py [--loose]   (prints file:line and context; exit 1 if any found)
"""
import re, sys, glob, os
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
FILES = (glob.glob(f"{ROOT}/_pages/**/*.md", recursive=True) + glob.glob(f"{ROOT}/_learning/*.md")
         + glob.glob(f"{ROOT}/*.md") + glob.glob(f"{ROOT}/_includes/*.html") + glob.glob(f"{ROOT}/_layouts/*.html")
         + glob.glob(f"{ROOT}/_data/*.yml") + [f"{ROOT}/_config.yml"])
SKIP_DIRS = ("/redirects/", "/learning-design/outreach-feedback.md", "/learning-design/enablement-feedback.md", "/learning-design/teaching-feedback.md")   # feedback = participants' own words
LOOSE = "--loose" in sys.argv
LOOSE_PAT = re.compile(r"(?:^|[ (])([\w'’-]+(?: [\w'’-]+){0,3}), ([\w'’-]+(?: [\w'’-]+){0,3}) (and|or) ([\w'’-]+)")
PAT = re.compile(r", ([^,.;:!?\n()\[\]]{2,50}?) (and|or) (?=[^,\n]{1,60}(?:[.;:!?)]|$| \())")
def prose_lines(text):
    text = re.sub(r"\A---\n.*?\n---\n", lambda m: "\n"*m.group(0).count("\n"), text, flags=re.S)  # front matter
    in_code = False
    for i, line in enumerate(text.split("\n"), 1):
        if line.strip().startswith("```"): in_code = not in_code; continue
        if in_code or line.lstrip().startswith(">"): continue                      # quotes
        if re.match(r'^\s*(?:[-*]\s+)?["“]', line): continue                          # quoted comments
        if re.match(r"^\s*(?:[-*]\s+)?[A-Z][\w'’.-]+(?:-\w+)?, [A-Z]\.", line): continue   # citation: "Surname, G."
        line = re.sub(r"\]\([^)]*\)", "]", line)                                    # drop link targets
        line = re.sub(r"<[^>]+>", " ", line)                                        # drop tags
        yield i, line
bad = 0
for f in sorted(FILES):
    if any(d in f for d in SKIP_DIRS) or not os.path.isfile(f): continue
    for i, line in prose_lines(open(f).read()):
        for m in (LOOSE_PAT if LOOSE else PAT).finditer(line):
            ctx = line[max(0, m.start()-45): m.end()+35].strip()
            print(f"{os.path.relpath(f, ROOT)}:{i}: …{ctx}…"); bad += 1
print(f"\n{bad} candidate(s)")
sys.exit(1 if bad else 0)
