# Portfolio site: project instructions

Jekyll site for gailcarmichael.com (migrated from Drupal 7). See `README.md` for setup and `docs/content-map.md` for how the old content maps to the new structure.

## Writing style

- **Always use the Oxford (serial) comma** in site prose: "courses, games, and programs", not "courses, games and programs". This applies to everything written for the site: page copy, card summaries, headings, navigation text, and notes. Apply it to any new or edited text.
- **Do not alter other people's words.** Quotes, blockquotes, participant feedback (`_pages/academic/teaching/feedback.md` and `_pages/learning-design/feedback.md`), titles of articles and publications, and citations stay exactly as written, even if they lack the Oxford comma.
- Run `python3 scripts/check_style.py` (add `--loose` for a wider net) after writing or migrating prose. It lists likely misses; many hits are false positives (pairs such as "A and B", or clause commas), so judge each one.

## Generated pages

Most pages are produced by `scripts/migrate.py` from the old database dump (marked `generated: true`). Fix wording there (see `BODY_EDITS`) so it survives regeneration, or remove `generated: true` from a page once it is being edited by hand.

## Git

Identity for this repo is the personal one (`git config user.email` should be the personal address). The remote uses the SSH alias `github-personal`; never change it to a plain github.com URL. Do not push without asking.
