# Portfolio site

Jekyll site for gailcarmichael.com (migrated from Drupal 7).

## Local development
Requires Ruby 3.x+ (Homebrew: `brew install ruby`, then put `/opt/homebrew/opt/ruby/bin` on PATH).

    bundle config set --local path vendor/bundle
    bundle install
    bundle exec jekyll serve

`backup/` (ignored by git) holds the original site files and database dump used for the migration.

## Content migration
`scripts/migrate.py` generated most pages (those marked `generated: true`) from the old Drupal database
dump in `backup/db/`, following `docs/content-map.md`. Once you start editing generated pages by hand,
remove the `generated: true` line from them so the script never overwrites your changes.
Heavy archives (`.exe`, `.zip`, `.jar` from mini-course and processing) are staged in
`backup/release-assets/` for upload as a GitHub Release.
