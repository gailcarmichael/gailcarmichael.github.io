# Unpublished material

Everything here is kept in git but excluded from the site build (see `exclude:` in `_config.yml`), so none of it is served. Each item can be restored.

| Item | What it is | Why it is unpublished | Old URL | To restore |
|---|---|---|---|---|
| `certifications/certifications.md` | Carleton teaching certificates (GUTS, TA Skills, Mindtrust) | Old enough to retire from the site (decided December 2026) | `/teaching/certifications` (now redirects to `/academic/teaching/`) | Move the file to `_pages/academic/teaching/certifications.md`, add `section: teaching` and a `section_order`, and delete the redirect stubs `_pages/redirects/teaching__certifications.md` and `node__33.md` |
| `feedback/course-feedback.md` | Student comments on university courses (courses and general sections of the old Feedback page) | Full archive. A curated selection was restored in December 2026 as `/learning-design/teaching-feedback/`; the rest is kept here | `/teaching/feedback` (redirects to `/academic/teaching/`) | Move to `_pages/academic/teaching/feedback.md`, add `section: teaching` and a `section_order`, and add a rail link back from the Teaching overview |
| `processing-projects/` | Eight Processing (Java applet) sketches that used to illustrate the workshops | Java applets no longer run in modern browsers; see that folder's README | `/processing/<name>/` | See `processing-projects/README.md` |
| `service-items.md` | Photography club, Mindtrust, and the personal Athletics section from the old Community page | Personal or duplicated elsewhere (decided December 2026) | `/academic/community/` (now `/academic/service/`) | Add the lines back to `scripts/migrate.py` edits for node 4 (remove the matching `re_sub` cuts) |
| `cu-there/cu-there.md` | CU There, a QR-code campus journey (player-facing page: thanks, QR code download, survey, support, version 2 notice) | Written for students playing the game, with no design content; to be replaced with a proper case study (decided December 2026) | `/learning-design/cu-there/`, `/cuthere`, `/carletonquest` (now redirect to `/learning-design/`) | Move the file to `_learning/cu-there.md`, remove `generated: true`, and drop the `"75"` and `"82"` entries from `EXTRA_REDIRECTS` in `scripts/migrate.py` |
| `migration/` | `migrate.py` and `dbparse.py`, the scripts that generated the site from the old Drupal database | Migration finished and the site is hand-maintained (decided December 2026); running it again would overwrite hand edits | n/a | Move back to `scripts/` and fix its paths, only if you need to rebuild from the database dump |

When you retire another page, move it into a subfolder here, add a row to this table, and redirect its old URL to the nearest living page.
