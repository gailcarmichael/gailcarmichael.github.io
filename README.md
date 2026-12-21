# Portfolio site

Jekyll site for gailcarmichael.com (migrated from Drupal 7).

## Local development
Requires Ruby 3.x+ (Homebrew: `brew install ruby`, then put `/opt/homebrew/opt/ruby/bin` on PATH).

    bundle config set --local path vendor/bundle
    bundle install
    bundle exec jekyll serve

`backup/` (ignored by git) holds the original site files and database dump used for the migration.
