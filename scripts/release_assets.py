#!/usr/bin/env python3
"""Stage and link the heavy archive files (.exe, .zip, .jar) that live in a GitHub Release.

  python3 scripts/release_assets.py stage     copy all the files from backup/release-assets/ to
                                              backup/release-upload/ with flat, URL-safe names, and write
                                              backup/release-manifest.json
  python3 scripts/release_assets.py rewrite   point the links in mini-course/, processing/ and gocodegirl/
                                              pages at the release (run only after the files are uploaded)

Run from the repo root. backup/ is git-ignored.
"""
import glob, json, os, re, shutil, sys, urllib.parse

SRC = "backup/release-assets"
OUT = "backup/release-upload"
MANIFEST = "backup/release-manifest.json"
TAG = "archive-assets"
BASE = f"https://github.com/gailcarmichael/gailcarmichael.github.io/releases/download/{TAG}/"
PAGES = [p for pat in ("mini-course/**/*.html", "processing/**/*.html", "gocodegirl/**/*.html")
         for p in glob.glob(pat, recursive=True)]
ATTR = re.compile(r'''((?:href|src)=)(["'])((?:(?!\2).)+?\.(?:exe|zip|jar))\2''', re.I)

def assets():
    out = []
    for root, _, fs in os.walk(SRC):
        for f in fs:
            if not f.startswith("."):
                out.append(os.path.relpath(os.path.join(root, f), SRC))
    return set(out)

def resolve(page, url, known):
    u = urllib.parse.unquote(url)
    u = re.sub(r"^https?://(www\.)?gailcarmichael\.com/", "/", u)
    if re.match(r"^https?://", u):
        return None
    path = u.lstrip("/") if u.startswith("/") else os.path.normpath(os.path.join(os.path.dirname(page), u))
    return path if path in known else None

def flat(path):
    name = re.sub(r"^mini-course/", "", path).replace("/", "-")
    name = re.sub(r"[^A-Za-z0-9._-]+", "_", name)
    return name.strip("_")

def refs():
    known = assets()
    found = {}
    for page in PAGES:
        text = open(page, errors="ignore").read()
        for m in ATTR.finditer(text):
            r = resolve(page, m.group(3), known)
            if r:
                found.setdefault(r, set()).add(page)
    return known, found

def stage():
    known, found = refs()
    names = {p: flat(p) for p in known}
    assert len(set(names.values())) == len(names), "name collision"
    shutil.rmtree(OUT, ignore_errors=True); os.makedirs(OUT)
    for p, n in names.items():
        shutil.copy2(os.path.join(SRC, p), os.path.join(OUT, n))
    json.dump(names, open(MANIFEST, "w"), indent=1, sort_keys=True)
    size = sum(os.path.getsize(os.path.join(OUT, n)) for n in names.values())
    print(f"staged {len(names)} of {len(known)} files ({size/1e6:.0f} MB) in {OUT}/")
    print(f"{len(found)} are linked from pages; the other {len(known) - len(found)} are staged so nothing is lost")

def rewrite():
    names = json.load(open(MANIFEST))
    known = set(names)
    n = 0
    for page in PAGES:
        text = open(page, errors="ignore", newline="").read()
        def sub(m):
            nonlocal n
            r = resolve(page, m.group(3), known)
            if not r: return m.group(0)
            n += 1
            return f"{m.group(1)}{m.group(2)}{BASE}{urllib.parse.quote(names[r])}{m.group(2)}"
        new = ATTR.sub(sub, text)
        if new != text: open(page, "w", newline="").write(new)
    print(f"rewrote {n} links")

if __name__ == "__main__":
    {"stage": stage, "rewrite": rewrite}[sys.argv[1]]()
