# Content map: old Drupal site to new Jekyll site

One row per node from the old site (93 in total). **Please review the Action and Destination columns and
mark anything you disagree with.** Every old URL (alias and `/node/N`) will redirect to the new location,
so merging or moving costs nothing.

Actions: **KEEP** (own page), **MERGE** (combined into the destination), **FOLD** (becomes a section or dated
entry), **SPLIT** (divided across destinations), **ARCHIVE** (kept, hidden from navigation), **REDIRECT** (URL only),
**DROP** (not carried over).

Totals: ARCHIVE 3, DROP 3, FOLD 17, KEEP 12, MERGE 55, REDIRECT 1, SPLIT 2.

## New site structure

```
Primary                               Academic (secondary nav)
/               Home (new)            /academic/                 hub (new)
/learning-design/          case-study index      /academic/research/        index + 8 project pages
  /learning-design/dev-degree/            NEW    /academic/publications/    publications + talks (data-driven)
  /learning-design/grams-house/                  /academic/teaching/        positions, certifications
  /learning-design/mini-course/                    /academic/teaching/philosophy/
  /learning-design/processing-workshops/           /academic/teaching/feedback/
  /learning-design/learn-python/                 /academic/recognition/     awards + media + news items
  /learning-design/outreach-workshops/           /academic/community/
  /learning-design/intro-computational-thinking/
  /learning-design/cs1-cs2/                      Not in nav
  /learning-design/cu-there/                     /creative/   /archive/
/experience/    employment + skills + certs, with /experience/projects/
/about/  (new)   /contact/  (new)

Static files that stay at their URLs: /gocodegirl/  /processing/  /mini-course/  /thesis/
```

## Things this map needs from you
1. **Dev Degree** (Shopify) and everything after 2019 (including your current role) isn't on the old site.
   Those are new writing; I'll leave clearly marked placeholders.
2. **Home, About and Contact** are new pages. The old Home was a placeholder ('Hey home page!').
3. The four **course-era technical projects** (poker system, bookstore, street SOM, 3D slice) are kept but low-profile. Say if you'd rather archive them.
4. **Graphics applets** (57) are filed under Research. The Java applets no longer run in browsers.

## Map

| Node | Old URL | Title | Type | Action | New location | Note |
|---|---|---|---|---|---|---|
| 1 | `/research` | Research | page | **MERGE** | /academic/research/ | Three index pages become one Research page |
| 2 | `/teaching` | Teaching | page | **MERGE** | /academic/teaching/ | Teaching index + TA, TA Mentor, Faculty Instructor positions + the 'I was hired' story |
| 4 | `/extracurricular` | Community Involvement | page | **MERGE** | /academic/community/ | Community involvement: CUWISE, Let's Talk Science, CCSS |
| 8 | `/awards` | Awards | page | **MERGE** | /academic/recognition/ | Awards + Media Attention (15k chars) in one page |
| 10 | `/creative` | Creative | page | **MERGE** | /creative/ | Small photography page; not in main nav |
| 11 | `/home` | Home | page | **DROP** | (none) | Home placeholder, 'New Portfolio' 2010 post, old Drupal 404 page |
| 13 | `/node/13` | New Portfolio | story | **DROP** | (none) | Home placeholder, 'New Portfolio' 2010 post, old Drupal 404 page |
| 14 | `/work` | Technical Experience | page | **MERGE** | /experience/ | Intro + employment intro |
| 15 | `/work/projects/eps` | Electronic Poker System | page | **KEEP** | /experience/projects/<slug>/ | Course-era software projects: eps, bms, streetsom, 3dslice. Low priority for hiring managers; kept, but off the main nav |
| 16 | `/work/technical` | Technical Skills | page | **SPLIT** | /experience/ (data) | Skills become structured data in _data/skills.yml, to refresh later |
| 17 | `/work/projects` | Selected Projects | page | **MERGE** | /experience/projects/ | Index of earlier technical projects |
| 18 | `/work/projects/bms` | Bookstore Management System | page | **KEEP** | /experience/projects/<slug>/ | Course-era software projects: eps, bms, streetsom, 3dslice. Low priority for hiring managers; kept, but off the main nav |
| 19 | `/work/projects/streetsom` | Street Selection Using Self-Organizing Maps | page | **KEEP** | /experience/projects/<slug>/ | Course-era software projects: eps, bms, streetsom, 3dslice. Low priority for hiring managers; kept, but off the main nav |
| 20 | `/work/employment` | Selected Employment Details | page | **MERGE** | /experience/ | Intro + employment intro |
| 21 | `/work/employment/corel` | Corel Corporation | page | **MERGE** | /experience/ | Corel and Ross Video become sections of one page |
| 22 | `/work/employment/rossvideo` | Ross Video | page | **MERGE** | /experience/ | Corel and Ross Video become sections of one page |
| 23 | `/teaching/assignments/ta` | Teaching Assistant | page | **MERGE** | /academic/teaching/ | Teaching index + TA, TA Mentor, Faculty Instructor positions + the 'I was hired' story |
| 24 | `/teaching/assignments/tamentor` | TA Mentor | page | **MERGE** | /academic/teaching/ | Teaching index + TA, TA Mentor, Faculty Instructor positions + the 'I was hired' story |
| 25 | `/work/media` | Media Attention | page | **MERGE** | /academic/recognition/ | Awards + Media Attention (15k chars) in one page |
| 26 | `/work/projects/3dslice` | An Implementation of Piecewise-Linear Interpolat | page | **KEEP** | /experience/projects/<slug>/ | Course-era software projects: eps, bms, streetsom, 3dslice. Low priority for hiring managers; kept, but off the main nav |
| 27 | `/teaching/assignments` | Teaching Assignments | page | **SPLIT** | /learning-design/dev-degree/ (NEW) + /academic/teaching/ | The Dev Degree (Shopify) instructor item belongs in a new case study; the rest goes to Teaching. YOU will need to write the Dev Degree case study |
| 28 | `/teaching/assignments/ci` | Contract Instructor | page | **MERGE** | /learning-design/intro-computational-thinking/ | Latest course design (2014) + contract instructor story |
| 29 | `/teaching/assignments/mini-course` | Mini-Course Designer and Instructor | page | **MERGE** | /learning-design/mini-course/ | Course design + instructor page; 288 MB of games/zips go to a Release |
| 30 | `/extracurricular/cuwise` | Carleton University Women in Science and Enginee | page | **MERGE** | /academic/community/ | Community involvement: CUWISE, Let's Talk Science, CCSS |
| 31 | `/extracurricular/lts` | Let's Talk Science | page | **MERGE** | /academic/community/ | Community involvement: CUWISE, Let's Talk Science, CCSS |
| 32 | `/extracurricular/ccss` | Carleton Computer Science Society | page | **MERGE** | /academic/community/ | Community involvement: CUWISE, Let's Talk Science, CCSS |
| 33 | `/teaching/certifications` | Certifications | page | **FOLD** | /academic/teaching/ | Certifications (GUTS etc.) become a section |
| 34 | `/teaching/workshops` | Workshops | page | **MERGE** | /learning-design/outreach-workshops/ | Workshops, Girl Develop It Ottawa, Go Code Girl; /gocodegirl/ files stay in place |
| 35 | `/teaching/coursedesign` | Course Design | page | **MERGE** | /learning-design/cs1-cs2/ | Course design index + CS1 + CS2 |
| 36 | `/research/publications` | Publications and Presentations | page | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 37 | `/node/37` | File Not Found | page | **DROP** | (none) | Home placeholder, 'New Portfolio' 2010 post, old Drupal 404 page |
| 38 | `/node/38` | Local Winner in Scott Kelby's Worldwide Photowal | story | **MERGE** | /creative/ | Small photography page; not in main nav |
| 39 | `/teaching/philosophy` | Teaching Philosophy | page | **KEEP** | /academic/teaching/philosophy/ | 10k chars; keep as-is for now |
| 40 | `/teaching/coursedesign/introforarts2010` | Introduction to Computers for Arts and Social Sc | page | **ARCHIVE** | /archive/intro-for-arts-2010/ and -2011/ | Older course versions, linked from the 2014 case study; 29 uploads |
| 41 | `/teaching/coursedesign/mini-course` | Computer Science and Games: Just for Girls! | page | **MERGE** | /learning-design/mini-course/ | Course design + instructor page; 288 MB of games/zips go to a Release |
| 42 | `/teaching/feedback` | Feedback | page | **KEEP** | /academic/teaching/feedback/ | 23k chars of student and participant comments; keep as-is |
| 43 | `/node/43` | Communications of ACM Blogger | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 44 | `/research/projects` | Past Projects | page | **MERGE** | /academic/research/ | Three index pages become one Research page |
| 45 | `/research/projects/panoramas` | Matching Spherical Panoramas and Planar Photogra | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 46 | `/research/projects/fingerprint` | Detecting Open Source Intellectual Property Viol | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 47 | `/research/projects/suffixarrays` | Comparing Static and Dynamic Suffix Arrays | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 48 | `/node/48` | Expanded Research Section | story | **FOLD** | /academic/research/ | PhD proposal + Carleton article: dated entries. 48 ('Expanded Research Section') is site-meta and dropped |
| 49 | `/node/49` | Anita Borg Institute for Women in Technology Boa | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 50 | `/research/projects/gramshouse` | Gram's House: A Game For Girls and Computer Scie | page | **MERGE** | /learning-design/grams-house/ | Page + 3 news items become one case study; research angle links to /academic/research/ |
| 51 | `/research/current` | Current Projects | page | **MERGE** | /academic/research/ | Three index pages become one Research page |
| 52 | `/node/52` | Gram's House: A Game For Girls and Computer Scie | story | **MERGE** | /learning-design/grams-house/ | Page + 3 news items become one case study; research angle links to /academic/research/ |
| 53 | `/node/53` | Great Canadian Appathon | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 54 | `/node/54` | Nicol Challenge Top 8 Finalist | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 55 | `/node/55` | Demoing Gram's House at Games for Change Festiva | story | **MERGE** | /learning-design/grams-house/ | Page + 3 news items become one case study; research angle links to /academic/research/ |
| 56 | `/research/projects/cognitivear` | Understanding the Power of Augmented Reality for | page | **MERGE** | /academic/research/cognitivear/ | Project page + its publication announcement |
| 57 | `/work/projects/learngraphics` | Graphics Theory Educational Applets | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 58 | `/node/58` | Featured in 'Women In Tech You Need To Follow On | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 59 | `/node/59` | Photo Published in 'More of Our Canada' Magazine | story | **MERGE** | /creative/ | Small photography page; not in main nav |
| 60 | `/teaching/coursedesign/introforarts2011` | Introduction to Computers for Arts and Social Sc | page | **ARCHIVE** | /archive/intro-for-arts-2010/ and -2011/ | Older course versions, linked from the 2014 case study; 29 uploads |
| 61 | `/research/projects/nonlinearstory` | Nonlinear Story and Games | page | **MERGE** | /academic/research/nonlinear-story/ | Project + Jason and the Golden Fleece GitHub story |
| 62 | `/extracurricular/gdiottawa` | Girl Develop It Ottawa | page | **MERGE** | /learning-design/outreach-workshops/ | Workshops, Girl Develop It Ottawa, Go Code Girl; /gocodegirl/ files stay in place |
| 63 | `/node/63` | Girl Develop It Ottawa: Intro to Scratch Program | story | **MERGE** | /learning-design/outreach-workshops/ | Workshops, Girl Develop It Ottawa, Go Code Girl; /gocodegirl/ files stay in place |
| 64 | `/teaching/prev-philosophy` | Previous Teaching Philosophy | page | **ARCHIVE** | /archive/previous-teaching-philosophy/ |  |
| 65 | `/node/65` | Nominated for Outstanding TA Award | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 66 | `/node/66` | Winner of School of Computer Science TA Excellen | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 67 | `/node/67` | Featured in 'Bit by Bit,' a book on careers for  | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 68 | `/node/68` | New Publication: Understanding the Power of Augm | story | **MERGE** | /academic/research/cognitivear/ | Project page + its publication announcement |
| 69 | `/processing/workshop` | Create Interactive Art and More! Learn to Progra | page | **REDIRECT** | /learning-design/processing-workshops/ | Empty page; just keep the old URL working |
| 70 | `/processing-workshop` | Create Interactive Art and More! Learn to Progra | page | **MERGE** | /learning-design/processing-workshops/ | Node 69 is an empty duplicate (redirect only) |
| 71 | `/node/71` | Slides for 'Interactive Storytelling' Can-Con Ta | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 72 | `/research/projects/storycsed` | Computer Science Education and Story | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 73 | `/node/73` | Recent Speaking Engagements | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 74 | `/node/74` | Research Article About Me | story | **FOLD** | /academic/research/ | PhD proposal + Carleton article: dated entries. 48 ('Expanded Research Section') is site-meta and dropped |
| 75 | `/cuthere` | CU There | page | **MERGE** | /learning-design/cu-there/ | QR-code campus app, v1 and v2 |
| 78 | `/teaching/coursedesign/processing` | One-Day Programming Workshops Using Processing | page | **MERGE** | /learning-design/processing-workshops/ | Node 69 is an empty duplicate (redirect only) |
| 79 | `/node/79` | Go Code Girl | story | **MERGE** | /learning-design/outreach-workshops/ | Workshops, Girl Develop It Ottawa, Go Code Girl; /gocodegirl/ files stay in place |
| 80 | `/node/80` | Poster Presentation at GRAND 2013 | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 81 | `/node/81` | Faculty Instructor | story | **MERGE** | /academic/teaching/ | Teaching index + TA, TA Mentor, Faculty Instructor positions + the 'I was hired' story |
| 82 | `/carletonquest` | Carleton Quest 2.0: CU There | page | **MERGE** | /learning-design/cu-there/ | QR-code campus app, v1 and v2 |
| 83 | `/research/projects/emergentstories` | Creating a Sense of Coherence in Open-World Adve | page | **KEEP** | /academic/research/<slug>/ | storycsed, emergentstories, panoramas (thesis), fingerprint, suffixarrays, graphics-applets (57) |
| 84 | `/node/84` | Recipient of Carleton University's Faculty of Sc | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 85 | `/learn-python` | Learn to Program With Python | page | **MERGE** | /learning-design/learn-python/ | Course design + the hosted lesson page |
| 86 | `/teaching/coursedesign/learnpython` | Learning to Program With Python | page | **MERGE** | /learning-design/learn-python/ | Course design + the hosted lesson page |
| 87 | `/node/87` | Featured in TechGirls Canada's Portraits of Stre | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 88 | `/node/88` | Gram's House NSF AISL Pathways Grants Funded | story | **MERGE** | /learning-design/grams-house/ | Page + 3 news items become one case study; research angle links to /academic/research/ |
| 89 | `/teaching/coursedesign/introforarts` | Introduction to Computational Thinking for Arts  | page | **MERGE** | /learning-design/intro-computational-thinking/ | Latest course design (2014) + contract instructor story |
| 90 | `/teaching/assignments/instructor` | Faculty Instructor | page | **MERGE** | /academic/teaching/ | Teaching index + TA, TA Mentor, Faculty Instructor positions + the 'I was hired' story |
| 91 | `/teaching/coursedesign/cs2` | Introduction to Computer Science II | page | **MERGE** | /learning-design/cs1-cs2/ | Course design index + CS1 + CS2 |
| 92 | `/node/92` | Jason and the Golden Fleece on Github | story | **MERGE** | /academic/research/nonlinear-story/ | Project + Jason and the Golden Fleece GitHub story |
| 93 | `/node/93` | PhD Thesis Proposal Complete | story | **FOLD** | /academic/research/ | PhD proposal + Carleton article: dated entries. 48 ('Expanded Research Section') is site-meta and dropped |
| 94 | `/teaching/coursedesign/cs1` | Introduction to Computer Science I | page | **MERGE** | /learning-design/cs1-cs2/ | Course design index + CS1 + CS2 |
| 95 | `/node/95` | Keynoting at Women and Technology 2015 | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 96 | `/speaking` | Speaking | page | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 97 | `/node/97` | Joining Shopify | story | **FOLD** | /experience/ + /academic/recognition/ | Shopify news items; job entry on Experience, Carleton newsroom feature on Recognition |
| 98 | `/node/98` | Featured on GEreports Women in STEM Series | story | **FOLD** | /academic/recognition/ | News items become dated entries |
| 99 | `/node/99` | Featured on Carleton Newsroom and New Role at Sh | story | **FOLD** | /experience/ + /academic/recognition/ | Shopify news items; job entry on Experience, Carleton newsroom feature on Recognition |
| 100 | `/node/100` | Presenting at SIGCSE 2018 | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |
| 101 | `/node/101` | Lightning Talk at SIGCSE 2019 | story | **MERGE** | /academic/publications/ | Publications + Speaking merged. Entries become data (_data/publications.yml, talks.yml). Includes SIGCSE 2018/19, keynotes, GRAND poster |

## Revisions after the first review

- **Work renamed to Learning Design** (`/learning-design/`), since "work" reads as employment. The old `/work` URL now redirects to Experience, which is what it meant on the old site.
- **Learning Design is grouped:** academic courses and programs (Dev Degree, Computational Thinking, CS1 and CS2); educational games (Gram's House, CU There); outreach, with three selected projects (mini-course, Processing workshops, Python) and a full list on the Outreach Workshops page.
- **Update stories folded in or dropped:** nodes 52, 55 and 88 (Gram's House) are absorbed into the page (the Imagine Cup and Games for Change history is now in the prototype section; the NSF grants were already there). Nodes 63 and 79 (outreach) duplicated existing content and are dropped; their URLs redirect.
- **TA Mentor workshops** moved from Outreach Workshops to the Teaching page, under TA Mentor.
- **Personal Processing projects** (Pirate Cooking, Pianoman, Bottle Sort, Joneses, Sheep, the graphics applets) are unpublished. They live in `unpublished/processing-projects/` with a README, and their old URLs no longer resolve.

## Revisions after the second review

- **No more "News" or "Updates" sections.** Every dated story was checked against the page it sat on. Most were duplicates (the old pages were kept current), so they were dropped; their URLs redirect. Facts that were only in a story were folded into the page: ABI Board of Advisors, CACM guest blogging, Nicol Challenge and the TA award nomination (Awards and Recognition); the PhD proposal (Research overview); Jason and the Golden Fleece on GitHub (Nonlinear story); the SIGCSE 2019 lightning talk (Publications); the photography items (Creative).
- **Long pages split into sections** with a right-hand secondary nav ("In this section" plus an "On this page" outline):
  - Teaching: overview, teaching assistant, TA mentor (with its workshops), faculty instructor, certifications, philosophy, feedback
  - Recognition: awards and honours; media attention
  - Community: overview, CU-WISE, Computer Science Society, Let's Talk Science
  - Publications and Speaking are now separate pages

## Revisions after the third review

- **Experience** became **Technical Experience** (`/technical-experience/`). The top page is a hand-written summary of work history and skills, with links to the sub-sections.
- Sub-sections: Industry Experience (`/industry/`: work history, Corel, Ross Video), Technical Skills (`/skills/`, from node 16), and Selected Projects (`/projects/`), which has four project pages beneath it.
- The right-hand rail supports two levels: a page with `parent: <url>` in its front matter is listed under that parent, and the parent expands whenever the visitor is on it or one of its children.
- The top navigation highlights the current section by URL prefix, so child pages keep their section lit.
- Old `/work` and `/node/14` redirect to the overview, `/work/technical` to Skills, `/work/employment*` to Industry Experience, and `/work/projects*` to the matching project pages.

## Revisions after the fourth review

- **Education Experience** (`/education-experience/`) was added before Technical Experience: a hand-written overview, **Work History** (the full teaching and education roles list, moved out of the old Teaching overview), and **Skills** (hand-written draft).
- **Learning Design** is now the **Learning Design Portfolio** (same `/learning-design/` URL). Its rail lists Overview, Teaching Philosophy (moved from `/academic/teaching/philosophy/`), and the case studies grouped by type (the `group` front matter field), plus Outreach Feedback (the Outreach section of the old Feedback page).
- **Academic → Teaching** now covers the university record only: Overview (rewritten around Carleton assignments), Faculty Instructor, Teaching Assistant, TA Mentor, and Feedback (courses and general sections).
- **Certifications** were retired to `unpublished/certifications/`. `unpublished/README.md` indexes everything unpublished, with how to restore each item.
- Nodes 2 and 27 (Teaching, Teaching Assignments) no longer render; their old URLs redirect to `/academic/teaching/`. Node 42 (Feedback) is split across two pages by section.

## Revisions after the fifth review

- **About** and **Contact** pages dropped. Old `/about` and `/contact` redirect to the home page. Connect links (GitHub now, LinkedIn once its URL is added to `_data/social.yml`) appear in the footer on every page.
- The "On this page" outline was removed from the rail; only section links remain.
- Course Feedback (Academic → Teaching) was archived to `unpublished/feedback/`; the Outreach Feedback page stays in the Learning Design Portfolio.
- CS1 and CS2 are now separate case studies (`/learning-design/cs1/`, `/learning-design/cs2/`).
- Girl Develop It chapter-leader history was removed; the workshops themselves stay in Outreach Workshops.

## Revisions after the sixth review

- Technical Experience's **Industry Experience** was renamed **Work History** (`/technical-experience/work-history/`), so both experience sections have the same sub-pages: Work History and Skills (Technical Skills, Education Skills), plus Selected Projects on the Technical overview and the Learning Design Portfolio for Education.
- Both overviews share one layout: intro, Selected roles, skills at a glance, Selected projects (tiles), See also. Education's project tiles are the featured portfolio case studies.
- Education Skills uses the Technical Skills format (bold name, one line, links to evidence).
