# Portfolio site: project instructions

Jekyll site for gailcarmichael.com (migrated from Drupal 7). See `README.md` for setup and `docs/content-map.md` for how the old content maps to the new structure.

## Writing style

- **Always use the Oxford (serial) comma** in site prose: "courses, games, and programs", not "courses, games and programs". This applies to everything written for the site: page copy, card summaries, headings, navigation text, and notes. Apply it to any new or edited text.
- **Do not alter other people's words.** Quotes, blockquotes, participant feedback (`_pages/learning-design/feedback.md`, and the archived `unpublished/feedback/`), titles of articles and publications, and citations stay exactly as written, even if they lack the Oxford comma.
- Run `python3 scripts/check_style.py` (add `--loose` for a wider net) after writing or migrating prose. It lists likely misses; many hits are false positives (pairs such as "A and B", or clause commas), so judge each one.

## Page maintenance

Every page is edited by hand. The old migration script is retired (kept in `unpublished/migration/` for reference only, and it would overwrite hand edits), so edit pages directly. A `source_nodes` line in front matter records which old Drupal nodes a page came from.

## Git

Identity for this repo is the personal one (`git config user.email` should be the personal address). The remote uses the SSH alias `github-personal`; never change it to a plain github.com URL. Do not push without asking.
