# Portfolio site

Jekyll site for gailcarmichael.com (migrated from Drupal 7).

## Local development
Requires Ruby 3.x+ (Homebrew: `brew install ruby`, then put `/opt/homebrew/opt/ruby/bin` on PATH).

    bundle config set --local path vendor/bundle
    bundle install
    bundle exec jekyll serve

`backup/` (ignored by git) holds the original site files and database dump used for the migration.

## Content migration
Most pages were first generated from the old Drupal database dump in `backup/db/`, following
`docs/content-map.md`. That migration is finished, and every page is now maintained by hand. The script
(`unpublished/migration/migrate.py` and its helper `dbparse.py`) is kept for reference only and would
overwrite hand edits if run again. Pages keep a `source_nodes` line in their front matter that records
which old Drupal nodes they came from.
Heavy archives (`.exe`, `.zip`, `.jar` from mini-course and processing) are staged in
`backup/release-assets/` for upload as a GitHub Release.
