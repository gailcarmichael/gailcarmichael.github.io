# Unpublished material

Everything here is kept in git but excluded from the site build (see `exclude:` in `_config.yml`), so none of it is served. Each item can be restored.

| Item | What it is | Why it is unpublished | Old URL | To restore |
|---|---|---|---|---|
| `certifications/certifications.md` | Carleton teaching certificates (GUTS, TA Skills, Mindtrust) | Old enough to retire from the site (decided December 2026) | `/teaching/certifications` (now redirects to `/academic/teaching/`) | Move the file to `_pages/academic/teaching/certifications.md`, add `section: teaching` and a `section_order`, and delete the redirect stubs `_pages/redirects/teaching__certifications.md` and `node__33.md` |
| `feedback/course-feedback.md` | Student comments on university courses (courses and general sections of the old Feedback page) | Old and not worth maintaining (decided December 2026) | `/teaching/feedback` (redirects to `/academic/teaching/`) | Move to `_pages/academic/teaching/feedback.md`, add `section: teaching` and a `section_order`, and add a rail link back from the Teaching overview |
| `processing-projects/` | Eight Processing (Java applet) sketches that used to illustrate the workshops | Java applets no longer run in modern browsers; see that folder's README | `/processing/<name>/` | See `processing-projects/README.md` |
| `service-items.md` | Photography club, Mindtrust, and the personal Athletics section from the old Community page | Personal or duplicated elsewhere (decided December 2026) | `/academic/community/` (now `/academic/service/`) | Add the lines back to `scripts/migrate.py` edits for node 4 (remove the matching `re_sub` cuts) |

When you retire another page, move it into a subfolder here, add a row to this table, and redirect its old URL to the nearest living page.
