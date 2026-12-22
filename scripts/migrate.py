#!/usr/bin/env python3
"""Convert the old Drupal 7 content (from the database dump) into Jekyll pages.

Reads backup/db/drupal.sql.gz (git-ignored) and writes generated pages to
_pages/ and _work/ following docs/content-map.md. Re-runnable: it only
overwrites files it generated (marked `generated: true`). Hand-written pages
(home, about, contact, hubs, dev-degree placeholder) are never touched.

Bodies are converted to Markdown with pandoc; internal links are
rewritten to the new URLs and old URLs become redirect_from entries.
"""
import os, re, sys, html, datetime, urllib.parse, glob, subprocess, shutil
sys.path.insert(0, os.path.dirname(__file__))
import dbparse as d

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
nodes = {n["nid"]: n for n in d.tbl("node")}
bodies = {b["entity_id"]: (b["body_value"] or "") for b in d.tbl("field_data_body")}
alias = {a["source"][5:]: a["alias"] for a in d.tbl("url_alias") if a["source"].startswith("node/")}

# ---------------------------------------------------------------- page spec
# Each page: dest URL, title, kind ("work" collection or "page"), and parts:
#   ("main", nid)             body, no heading
#   ("sec", nid, "Heading")   h2 section (heading None = node title)
#   ("entries", "Heading", [nids])  dated news items under an h2
PAGES = [
 # ---- Work case studies
 dict(dest="/learning-design/grams-house/", kind="work", title="Gram's House: A Game for Girls and Computer Science", category="games", order=1, featured=False,
      parts=[("main","50"),("absorbed",["52","55","88"])]),
 dict(dest="/learning-design/mini-course/", kind="work", title="Computer Science and Games: Just for Girls!", category="outreach", order=1, featured=False,
      parts=[("main","41"),("sec","29","Teaching the mini-course")]),
 dict(dest="/learning-design/processing-workshops/", kind="work", title="One-Day Programming Workshops Using Processing", category="outreach", order=2,
      parts=[("main","78"),("sec","70","Workshop materials")]),
 dict(dest="/learning-design/learn-python/", kind="work", title="Learn to Program With Python", category="outreach", order=3,
      parts=[("main","86"),("sec","85","Lesson materials")]),
 dict(dest="/learning-design/outreach-workshops/", kind="work", title="Outreach Workshops", category="outreach", list_page=True, order=9,
      parts=[("main","34"),("sec","62",None),("absorbed",["63","79"])]),
 dict(dest="/learning-design/intro-computational-thinking/", kind="work", title="Introduction to Computational Thinking for Arts and Social Science Students", category="courses", order=2,
      parts=[("main","89"),("sec","28","Teaching the course"),
             ("raw","<h2>Earlier versions</h2>\n<ul><li><a href=\"/archive/intro-for-arts-2010/\">Summer 2010 version</a></li>\n<li><a href=\"/archive/intro-for-arts-2011/\">Summer 2011 version</a></li></ul>")]),
 dict(dest="/learning-design/cs1/", kind="work", title="Introduction to Computer Science I", category="courses", order=3, parts=[("main","94"),
      ("raw",'<p>See also <a href="/learning-design/cs2/">Introduction to Computer Science II</a>.</p>')]),
 dict(dest="/learning-design/cs2/", kind="work", title="Introduction to Computer Science II", category="courses", order=4, parts=[("main","91"),
      ("raw",'<p>See also <a href="/learning-design/cs1/">Introduction to Computer Science I</a>.</p>')]),
 # ---- Technical Experience (overview page /technical-experience/ is hand-written)
 dict(dest="/technical-experience/work-history/", kind="page", title="Work History", section="technical", sec_order=2, nav="Work history",
      parts=[("main","14"),("sec","21",None),("sec","22",None),("absorbed",["97"])]),
 dict(dest="/technical-experience/skills/", kind="page", title="Technical Skills", section="technical", sec_order=3, nav="Technical skills", parts=[("main","16")]),
 dict(dest="/technical-experience/projects/", kind="page", title="Selected Projects", section="technical", sec_order=4, nav="Selected projects", parts=[("main","17")]),
 dict(dest="/technical-experience/projects/3dslice/", kind="page", title=None, section="technical", sec_order=1, parent="/technical-experience/projects/", nav="3D slice reconstruction", parts=[("main","26")]),
 dict(dest="/technical-experience/projects/streetsom/", kind="page", title=None, section="technical", sec_order=2, parent="/technical-experience/projects/", nav="Street selection (SOM)", parts=[("main","19")]),
 dict(dest="/technical-experience/projects/eps/", kind="page", title=None, section="technical", sec_order=3, parent="/technical-experience/projects/", nav="Electronic poker system", parts=[("main","15")]),
 dict(dest="/technical-experience/projects/bms/", kind="page", title=None, section="technical", sec_order=4, parent="/technical-experience/projects/", nav="Bookstore management", parts=[("main","18")]),
 # ---- Academic: research
 dict(dest="/academic/research/", kind="page", title="Research", section="research", sec_order=1, nav="Overview",
      parts=[("main","1"),("sec","51","Recent projects"),("sec","44","Past projects"),("absorbed",["93","74"])]),
 dict(dest="/academic/research/cognitivear/", kind="page", title=None, section="research", sec_order=5, group="Past projects", nav="Augmented reality and learning", parts=[("main","56"),("absorbed",["68"])]),
 dict(dest="/academic/research/nonlinear-story/", kind="page", title=None, section="research", sec_order=4, group="Past projects", nav="Nonlinear story and games", parts=[("main","61"),("absorbed",["92"])]),
 dict(dest="/academic/research/storycsed/", kind="page", title=None, section="research", sec_order=3, group="Recent projects", nav="Story and CS education", parts=[("main","72")]),
 dict(dest="/academic/research/emergentstories/", kind="page", title=None, section="research", sec_order=2, group="Recent projects", nav="Coherent emergent stories", parts=[("main","83")]),
 dict(dest="/academic/research/panoramas/", kind="page", title=None, section="research", sec_order=6, group="Past projects", nav="Panoramas and photos", parts=[("main","45")]),
 dict(dest="/academic/research/fingerprint/", kind="page", title=None, section="research", sec_order=8, group="Past projects", nav="Open source IP detection", parts=[("main","46")]),
 dict(dest="/academic/research/suffixarrays/", kind="page", title=None, section="research", sec_order=7, group="Past projects", nav="Suffix arrays", parts=[("main","47")]),
 dict(dest="/academic/research/graphics-applets/", kind="page", title=None, section="research", sec_order=9, group="Past projects", nav="Graphics theory applets", parts=[("main","57")]),
 # ---- Academic: publications and speaking
 dict(dest="/academic/publications/", kind="page", title="Publications", nav="Publications",
      parts=[("main","36"),("absorbed",["101","100"])],
      post=[(r"\Z", "\n\n## Writing\n\nI also wrote a blog for many years. See a [selection of my writing](/writing/).\n")]),
 dict(dest="/academic/speaking/", kind="page", title="Speaking", nav="Speaking",
      parts=[("main","96"),("absorbed",["71","73","95","80"])]),
 # ---- Academic: teaching (the overview /academic/teaching/ is hand-written; certifications are archived in unpublished/)
 dict(dest="/academic/teaching/faculty-instructor/", kind="page", title=None, section="teaching", sec_order=2, group="Teaching assignments", nav="Faculty instructor", parts=[("main","90"),("absorbed",["81"])]),
 dict(dest="/academic/teaching/ta/", kind="page", title=None, section="teaching", sec_order=3, group="Teaching assignments", nav="Teaching assistant", parts=[("main","23")],
      post=[(r"(?m)^((?:Winter 2009|Fall 2008|Fall 2007, Winter 2008): [^\n]+)$", r"### \1")]),
 dict(dest="/academic/teaching/ta-mentor/", kind="page", title=None, section="teaching", sec_order=4, group="Teaching assignments", nav="TA mentor",
      parts=[("main","24"),("tail","34","<h2>TA Mentor Workshops</h2>",0)],
      post=[(r"as \[TA Mentor\]\([^)]*\)", "as TA Mentor")]),
 # ---- Learning Design Portfolio: philosophy and outreach feedback (moved from the teaching section)
 dict(dest="/learning-design/philosophy/", kind="page", title=None, section="learning", sec_order=2, group="Approach", nav="Teaching philosophy", parts=[("main","39")]),
 dict(dest="/learning-design/outreach-feedback/", kind="page", title="Selected Outreach Feedback", section="learning", sec_order=51, nav="Outreach feedback", group="Feedback", no_redirects=True,
      parts=[("slice","42","<h2>Outreach</h2>","<h2>Teaching: Courses</h2>",True,0)]),
 # ---- Academic: recognition
 dict(dest="/academic/recognition/", kind="page", title="Awards and Recognition", section="recognition", sec_order=1, nav="Awards and recognition",
      parts=[("main","8"),("absorbed",["43","49","53","54","58","65","66","67","84","87","98","99"])]),
 dict(dest="/academic/recognition/media/", kind="page", title=None, section="recognition", sec_order=2, nav="Media attention", parts=[("main","25")]),
 # ---- Academic: community
 dict(dest="/academic/service/", kind="page", title="Service and Leadership", section="service", sec_order=1, nav="Overview", parts=[("main","4")]),
 dict(dest="/academic/service/cuwise/", kind="page", title=None, section="service", sec_order=2, group="Selected details", nav="CU-WISE", parts=[("main","30")]),
 dict(dest="/academic/service/ccss/", kind="page", title=None, section="service", sec_order=3, group="Selected details", nav="Computer Science Society", parts=[("main","32")]),
 dict(dest="/academic/service/lets-talk-science/", kind="page", title=None, section="service", sec_order=4, group="Selected details", nav="Let's Talk Science", parts=[("main","31")]),
 dict(dest="/creative/", kind="page", title="Creative", parts=[("main","10"),("absorbed",["38","59"])]),
 # ---- Archive
 dict(dest="/archive/intro-for-arts-2010/", kind="page", title=None, parts=[("main","40")]),
 dict(dest="/archive/intro-for-arts-2011/", kind="page", title=None, parts=[("main","60")],
      post=[(r"(?m)^((?:Student|Teaching Assistant) Testimonials)$", r"## \1")]),
 dict(dest="/archive/previous-teaching-philosophy/", kind="page", title=None, parts=[("main","64")]),
]
SUMMARY_OVERRIDE = {
 "/learning-design/mini-course/": "A week-long computer science and games mini-course for grade eight girls, run through Carleton University's Enrichment Mini-Course Program.",
 "/learning-design/processing-workshops/": "One-day workshops that teach beginners programming concepts through interactive art with Processing.",
 "/learning-design/learn-python/": "A two-part beginner course on programming with Python, first offered through Girl Develop It Ottawa in June 2014.",
 "/learning-design/outreach-workshops/": "The workshops I have designed and delivered through Shopify, CU-WISE, and other opportunities.",
 "/learning-design/intro-computational-thinking/": "An introductory computational thinking course for arts and social science students, as it evolved from 2010 to 2014.",
 "/learning-design/cs1/": "Design of the first programming course for computer science majors, including its calendar description, learning objectives, and topics.",
 "/learning-design/cs2/": "Design of the second programming course for computer science majors, including its calendar description, learning objectives, and topics.",
}
# Per-node edits applied to the source HTML before conversion
BODY_EDITS = {
 "51": [("replace", "Work section's", "Technical Experience section's"),
        ("re_sub", r"of the research projects I(?:'|&#39;|&rsquo;|’)m currently working on\.", "of my recent research projects.")],
 "44": [("replace", "Work section's", "Technical Experience section's")],
 # Girl Develop It: keep the workshops, drop the chapter-leader role history
 # sentences pointing at the retired course Feedback page
 "24": [("re_sub", r'(?s)<p>\s*You can see more feedback <a[^>]*>here</a>\.?\s*</p>|You can see more feedback <a[^>]*>here</a>\.', "")],
 "60": [("re_sub", r'<p>Please see the <a[^>]*>Feedback page</a> for general commentary[^<]*</p>', "")],
 "62": [("re_sub", r'(?s)\A<p>I am the chapter lead.*?(?=<h2>Intro to Scratch)',
         '<p>I designed and taught workshops for the Ottawa chapter of <a href="http://girldevelopit.com/">Girl Develop It</a>, which offers programming classes for women.</p>\n\n')],
 "4": [("re_sub", r"(?s)(<h[1-3][^>]*>\s*Leadership\s*</h[1-3]>)", "<h2>Industry service and volunteering</h2>\n<ul>\n<li>Women of Cisco Canada, communications co-lead on the board (2024&ndash;present)</li>\n<li>Women&#39;s employee community in Products and Technology at Splunk / Cisco: events committee co-lead, International Women&#39;s Day mentoring program, and two virtual LEGO workshops (2024&ndash;2025)</li>\n<li>Workshops on algorithms and programming for a women&#39;s employee group at Splunk (2024)</li>\n<li>Speed mentor, International Girls in ICT Day (2025)</li>\n<li>Contributor to the NCWIT Aspirations in Computing awards committee, which brought the award to Canada (2019)</li>\n<li>Expert participant in a workshop on Canada Learning Code&#39;s K-12 computer science framework (2020)</li>\n<li>Guest session for a girls&#39; engineering camp, Virtual Ventures at Carleton University (2019)</li>\n</ul>\n\\1"),
       ("re_sub", r'\s*<li><a href="/extracurricular/gdiottawa">Girl Develop It! Ottawa</a>[^<]*</li>', ""),
       ("re_sub", r'\s*<li><a href="http://ngphotoclub.ca">[^<]*</a>[^<]*</li>', ""),
       ("re_sub", r'\s*<li><a href="http://sprott[^"]*">Mindtrust[^<]*</a>[^<]*</li>', ""),
       ("re_sub", r'\s*<li><a href="https://womenandtechcu[^"]*">[^<]*</a>[^<]*</li>', ""),
       ("re_sub", r'\s*<li><a href="http://www.cusec.net/">[^<]*</a>[^<]*</li>', ""),
       ("re_sub", r'\s*<li><a href="http://cuwise.blogspot.ca/2008/11[^"]*">[^<]*</a>[^<]*</li>', ""),
       ("re_sub", r'<p>\s*Some of the links below[^<]*</p>', "<p>Service, volunteering, and leadership roles from my student years onward.</p>"),
       ("re_sub", r"(?s)<h2>\s*Ongoing\s*</h2>\s*<ul>.*?</ul>\s*", ""),
       ("re_sub", r"(<h2>\s*Outreach and Education\s*</h2>\s*<ul>)", r'\1\n<li>Computer science outreach (see <a href="/learning-design/outreach-workshops/">workshops</a>)</li>\n<li><a href="http://compscigail.blogspot.com">The Female Perspective of Computer Science</a> (blogger)</li>'),
       ("re_sub", r"<h2>\s*Conference Leadership\s*</h2>\s*<ul>", r'<h2>Conference Leadership and Reviewing</h2>\n<ul>\n<li><a href="https://www.engage-csedu.org/">Engage CS Edu</a>, Reviewer (2018&ndash;2019)</li>'),
       ("cut_from_re", r"<h2>\s*Technical and Entrepreneurship Competitions")],
 # Technical Experience: industry page intro, typo, in-page links to the Corel and Ross Video sections
 "14": [("re_sub", r"July 2015\s*(?:&ndash;|–)\s*December 2016", "July 2015 &ndash; December 2015"),
       ("replace", "<p>Below is my software development employment history.&nbsp; A list of technical skills as well as details of selected jobs and projects are given via the menu at the left.</p>",
         "<p>Below is my software development employment history. Details of the Corel and Ross Video co-op terms follow further down this page.</p>"),
        ("replace", "Participan</strong>t", "Participant</strong>"),
        ("re_sub", r"(<strong>Software Developer</strong>)(\s*(?:&ndash;|–|-)\s*<a [^>]*>Shopify</a>)", r"\1, Merchant Analytics\2"),
        ("re_sub", r"(Mobile Web Developer)\s*(</strong>)\s*(?:&ndash;|–|-)\s*Heritage Passages Live Virtual Museum,", r"\1\2, Heritage Passages Live Virtual Museum &ndash;"),
        ("replace", '<a href="work/employment/rossvideo">[<em>more info</em>]</a>', '<a href="#ross-video">More about my work at Ross Video</a>'),
        ("replace", '<a href="work/employment/corel">[<em>more info</em>]</a>', '<a href="#corel-corporation">More about my work at Corel</a>')],
 # Technical Skills: real headings, drop editor debris
 "16": [("re_sub", r'<h2><br />\s*Libraries and Frameworks</h2>', "<h2>Libraries and frameworks</h2>"),
        ("re_sub", r'<h2><br />\s*Development Tools</h2>', "<h2>Development tools</h2>"),
        ("re_sub", r'<span class="rangySelectionBoundary".*?</span>', ""),
        ("replace", "<h2>Programming Languages</h2>", "<h2>Programming languages</h2>")],
 # outreach page: TA Mentor workshops are not outreach; they live on the TA Mentor page
 "34": [("cut_from_re", r"<h2>\s*TA Mentor Workshops</h2>")],
 # workshop materials: the personal Processing projects are unpublished (Java applets no longer run)
 "70": [("cut_from_re", r"<h2>\s*Examples of My Processing Projects")],
 # Gram's House: fold the 2011 update stories (52, 55, 88) into the prototype section
 "50": [("replace", "originally designed Gram's House together.</p>",
         "originally designed Gram's House together. It began as a prototype for Microsoft's Imagine Cup competition, and we submitted the first demo version in March 2011.</p>\n\n"
         "<p>The game did not make it through the first round of the competition, but I knew there was something special about the overall design that hadn't quite been done before. "
         "In June 2011 I demoed it at the Games for Change Festival to get feedback and look for collaborators who could help develop it further, since the best parts of the design never made it into the demo.</p>"),
        ("replace", "Gail Carmichael (this site), Carleton University", "Gail Carmichael, Carleton University")],
 # applet demos are unpublished for now
 "57": [("re_sub", r'(?s)(?:<p>\s*)?(?:<strong>\s*)?<a href="[^"]*processing/learngraphics2?/?">.*?</a>(?:\s*</strong>)?\.?(?:\s*</p>)?', ""),
        ("prepend", "<p><em>Note: these applets are no longer available online, because Java applets no longer run in modern browsers.</em></p>\n")],
 # Awards: fold in items that only existed as news stories (43, 49, 54, 65)
 "8": [("prepend", '<p class="note">See also <a href="/academic/recognition/media/">Media attention</a>, for coverage of my work in the press and online.</p>\n<h2>Industry recognition</h2>\n<ul>\n<li>Living our Values: Innovation, Splunk (2025)</li>\n<li>Nominated for Living our Values: Innovation, Splunk (2024)</li>\n</ul>\n'),
       ("re_sub", r"\Z", "\n<h2>Competitions</h2>\n<ul>\n<li><a href=\"http://www.greatcanadianappathon.com/\">Great Canadian Appathon</a>: 48 hour mobile game development competition, Top 15 (2011)</li>\n<li><a href=\"http://imaginecup.com/\">Microsoft Imagine Cup</a>: Game Design (2011)</li>\n<li>Computer Science Games (2007)</li>\n<li>ACM Programming Contest (2006)</li>\n</ul>\n"),
       ("replace", "<li>Celebrate HER Honoree (2012)</li>",
        "<li>Celebrate HER Honoree (2012)</li>\n\t<li>Nicol Challenge Top 8 Finalist (2011), with a mobile app idea to get girls interested in computer science (<a href=\"http://nicolchallenge.ca/final-results/\">finalists</a>, <a href=\"http://compscigail.blogspot.com/2011/03/nicol-challenge-and-my-latest-idea-for.html\">my blog post</a>)</li>\n"
        "\t<li>Invited to join the <a href=\"http://anitaborg.org/about/who-we-are/\">Anita Borg Institute for Women in Technology Board of Advisors</a> (2010)</li>\n"
        "\t<li>Official guest blogger for the <a href=\"http://cacm.acm.org/blogs/blog-cacm\">Communications of the ACM blog</a> at the <a href=\"http://www.gracehopper.org\">Grace Hopper Celebration of Women in Computing</a> (2010)</li>"),
       ("replace", "<li>School of Computer Science TA Excellence Award, Carleton University (2011-2012)</li>",
        "<li>School of Computer Science TA Excellence Award, Carleton University (2011-2012)</li>\n\t<li>Nominated for the Outstanding TA Award (2012), for TA work on the third-year 3D graphics game development course</li>")],
 # Research: fold in the PhD proposal story (93); replace the stale 'at left' sentence; Oxford comma in the leave list
 "1": [("re_sub", r"Current Research Interests", "Research Interests"),
       ("re_sub", r"Past Research Interests", "Earlier Research Interests"),
       ("re_sub", r"Part time student \([^<]*\)", "PhD is ABD, currently on pause"),
       ("replace", "<em>Publications and selected projects can be found at left.</em>",
        "<em>Publications are listed on the <a href=\"/academic/publications/\">Publications</a> page; selected projects are below.</em>"),
       ("replace", "<li>Thesis topic: emergent stories in games</li>",
        "<li>Thesis topic: emergent stories in games</li>\n\t<li>Passed the thesis proposal requirement on December 15, 2014 (<a href=\"http://compscigail.blogspot.ca/2015/01/on-completing-phd-proposal.html\">I wrote about the experience</a>)</li>")],
 # Speaking: contact line (no Contact page any more), and the CUSEC 2026 talk
 "96": [("re_sub", r"(<p>Carmichael, G\., Compton, K\.)", "<p>Carmichael, G. <strong>More than a Bootcamp, Less than a Degree: A One-Year Program to Retrain Industry Employees as Developers</strong>. <em>ACM SIGCSE Technical Symposium on Computer Science Education</em>, 2019. Lightning talk. [<a href=\"https://whova.com/embedded/session/sigcs_201902/501730/\">session</a>]</p>\n\\1"),
        ("re_sub", r"<a[^>]*>contact me</a>", "connect with me on <a href=\"https://www.linkedin.com/in/gailcarmichael/\">LinkedIn</a>"),
        ("re_sub", r"(?s)(<h2[^>]*>Invited Talks</h2>)", "\\1\n<p><strong>How to Become a Computing Educator &mdash; and Why You&#39;ll Love It</strong> (invited keynote speaker). <a href=\"https://2026.cusec.net/speakers/gail-carmichael\">Canadian University Software Engineering Conference (CUSEC)</a>, Montreal, January 2026.</p>\n<p><strong>Instructional engineering at Splunk: Strategies for effective technical onboarding</strong>. <a href=\"https://plusplus.co/events/instructional-engineering-at-splunk-strategies-for-effective-technical-onboarding\"><em>TechKnowCon</em></a> online series, 2024. About the <a href=\"/learning-design/engineering-onboarding/\">engineering onboarding program</a>.</p>\n<p><strong>How &ldquo;instructional engineers&rdquo; improve developer onboarding at Splunk</strong> (podcast guest). <a href=\"https://getdx.com/podcast/splunk-instructional-engineer-developer-onboarding/\"><em>Engineering Enablement</em></a>, hosted by Abi Noda, March 2024. About the <a href=\"/learning-design/engineering-onboarding/\">engineering onboarding program</a>.</p>")],
 # Nonlinear story: fold in the GitHub story (92)
 "61": [("replace", "<h2>Publications</h2>",
         "<h2>Game prototype</h2>\n\n<p>The current version of my <a href=\"https://github.com/gailcarmichael/goldenfleecegame\">Jason and the Golden Fleece game</a> is publicly available on GitHub. "
         "The game is functional, but not complete: the user interface and story engine work, but the content is a placeholder.</p>\n\n<h2>Publications</h2>")],
 # Publications: add the SIGCSE 2019 lightning talk (101), the only item not already listed
 "36": [("replace", "Presentations</h3>\n\n<p>",
         "Presentations</h3>\n\n<p>Carmichael, G. <strong>More than a Bootcamp, Less than a Degree: A One-Year Program to Retrain Industry Employees as Developers</strong>. <em>ACM SIGCSE Technical Symposium on Computer Science Education 2019</em>. Lightning talk. [<a href=\"https://whova.com/embedded/session/sigcs_201902/501730/\">session</a>]</p>\n\n<p>")],
 # Creative: replace the 'will one day be expanded' stub with the photography items from stories 38 and 59
 "25": [("regroup_media",)],
 # Oxford comma / stale layout reference
 "18": [("replace", "(physical, social and cultural)", "(physical, social, and cultural)")],
 "2":  [("replace", "course designs and more via the menu at left,", "course designs, and more through the links in this section,")],
 "40": [("replace", "security, software and tools", "security, software, and tools")],
 "10": [("set", "<p>A small selection of my photography. For more, see <a href=\"http://www.flickr.com/photos/gailcarmichael/sets/\">my Flickr photos</a>.</p>\n"
         "<h2>Photography recognition</h2>\n<ul>\n"
         "<li>Local winner of Scott Kelby's Worldwide Photowalk in Kemptville, Ontario (2010), with my photo of a used bookstore owner. I took part with the <a href=\"http://ngphotoclub.ca\">photo club</a>; the photo is on <a href=\"http://worldwidephotowalk.com/walk/kemptville-on-canada-downtown/\">the walk's page</a>.</li>\n"
         "<li>\"<a href=\"http://www.flickr.com/photos/gailcarmichael/4280089110/\">Fishing at Sunset</a>\" was published in Our Canada magazine's \"More of Our Canada\" issue (2011), my first published photo.</li>\n</ul>")],
}

# Media Attention (node 25): regroup the 31 items by type, most employer-relevant first.
# Each entry is (1-based item number in the original page, expected heading prefix).
MEDIA_GROUPS = [
 ("Education programs and industry", [(4,"Featured in article about Carleton Shopify"),(5,"Featured in article about Carleton alumni"),(6,"Featured in the GEreports")]),
 ("Profiles and interviews", [(8,"Featured on TechGirls"),(9,"Featured for WinIT"),(14,"Profiled in Book"),(13,"Mentioned in Women of Influence"),(15,"Featured on STEMinist"),
                              (12,"Featured in Research Article"),(23,"CBC Radio"),(11,"Video Interviewed"),(31,"Featured in Carleton Now")]),
 ("Lists of women in tech to follow", [(3,"Listed as an Inspirational Woman"),(17,"Featured in The Huffington Post"),(24,"Top 5 List of Women Tech Leaders")]),
 ("Events, panels, and competitions", [(1,"Involvement with Male Allyship"),(16,"Honoured at Celebrate Her"),(10,"Featured in News Article about Go Code Girl"),
                                      (19,"Featured in National Post"),(18,"Appathon Team Featured")]),
 ("Blog recognition", [(2,"Highlighted as a STEM Blogger"),(7,"Listed on List of Tech Blogs"),(20,"The Top 50"),(21,"10 Terrific Tech Blogs"),
                      (22,"Communications of ACM Blogroll"),(25,"I Love Your Blog"),(27,"Blog Mentioned in ACM SIGSOFT")]),
 ("Videos, scholarships, and other mentions", [(26,"I Am A Technical Woman"),(29,"Carleton School of Computer Science Video"),(28,"Carleton Donor Report"),(30,"2008 and 2009 Anita Borg")]),
]
def regroup_media(h):
    parts = re.split(r"(?=<h[1-6]>)", h)
    items = []
    for p_ in parts:
        if not p_.strip(): continue
        m = re.match(r"<h([1-6])>\s*(.*?)\s*</h\1>", p_, re.S)
        if m.group(1) == "3" and items:            # sub-quote that belongs to the previous item
            items[-1][1] += p_.replace("<h3>", "<h4>").replace("</h3>", "</h4>"); continue
        items.append([re.sub(r"\s+", " ", html.unescape(m.group(2))), p_[m.end():]])
    used = set(); out = ["<p>Selected coverage, grouped by type.</p>"]
    for gtitle, spec in MEDIA_GROUPS:
        out.append(f"<h2>{gtitle}</h2>")
        for num, prefix in spec:
            title, body = items[num-1]
            assert title.startswith(prefix), f"media item {num}: expected '{prefix}', found '{title}'"
            used.add(num); out.append(f"<h3>{html.escape(title)}</h3>{body}")
    assert used == set(range(1, len(items)+1)), f"media items not placed: {set(range(1,len(items)+1))-used}"
    return "\n".join(out)

def body_of(n):
    h = bodies.get(n, "").replace("\r\n", "\n")
    for op in BODY_EDITS.get(n, []):
        if op[0]=="cut_from_re":
            m = re.search(op[1], h); assert m, f"edit marker not found in node {n}"; h = h[:m.start()]
        elif op[0]=="replace":
            assert op[1] in h, f"replace target not found in node {n}"; h = h.replace(op[1], op[2])
        elif op[0]=="re_sub": h = re.sub(op[1], op[2], h)
        elif op[0]=="prepend": h = op[1] + h
        elif op[0]=="set": h = op[1]
        elif op[0]=="regroup_media": h = regroup_media(h)
    return h
# nodes that redirect somewhere without being rendered
EXTRA_REDIRECTS = {"75": "/learning-design/", "82": "/learning-design/", "69": "/learning-design/processing-workshops/", "20": "/technical-experience/work-history/", "11": "/", "13": "/", "37": "/", "48": "/academic/research/", "35": "/learning-design/", "42": "/learning-design/teaching-feedback/", "2": "/academic/teaching/", "27": "/academic/teaching/", "33": "/academic/teaching/"}
# nodes dropped from the body but whose URLs are redirected (list of link-only pages etc.) -> handled in EXTRA_REDIRECTS

# ----------------------------------------------------------------- url maps
node_dest = {}   # nid -> primary destination url
for p in PAGES:
    for part in p["parts"]:
        if part[0] in ("main","sec"): ids=[part[1]]
        elif part[0]=="entries": ids=part[2]
        elif part[0]=="absorbed": ids=part[1]
        elif part[0]=="slice": ids=[part[1]]
        else: continue
        for i in ids: node_dest.setdefault(i, p["dest"])
for i,dst in EXTRA_REDIRECTS.items(): node_dest.setdefault(i, dst)
# node 27 and 16 split / skip: ensure every node has a destination
missing = [i for i in nodes if i not in node_dest]
assert not missing, f"nodes without destination: {missing}"
node_dest["27"] = "/academic/teaching/"; node_dest["14"] = "/technical-experience/"
alias_dest = {"/"+a: node_dest[n] for n,a in alias.items() if n in node_dest}
alias_dest["/"] = "/"
alias_dest["/contact"] = "/"
alias_dest["/about"] = "/"

def real_paths():
    """URL paths that already exist as static folders/files (redirects must not shadow them)."""
    s=set()
    base=os.path.join(ROOT,"backup","site-files")
    for dd in ("gocodegirl","processing","mini-course","thesis","images"):
        for r,ds,fs in os.walk(os.path.join(base,dd)):
            rel="/"+os.path.relpath(r,base)
            s.add(rel); s.add(rel+"/")
    return s
REAL = real_paths()
NEW_URLS = {p["dest"] for p in PAGES} | {"/learning-design/","/academic/","/","/archive/","/learning-design/dev-degree/","/technical-experience/","/academic/teaching/","/education-experience/","/education-experience/work-history/","/education-experience/skills/"}

unresolved = []
def norm(path):
    path = path.rstrip("/")
    return path if path.startswith("/") else "/"+path

def rewrite_url(u, page_alias):
    u = u.strip()
    if not u or u.startswith(("#","mailto:","tel:","javascript:")): return u
    m = re.match(r"https?://(?:www\.)?gailcarmichael\.com(/.*)?$", u, re.I)
    if m: u = m.group(1) or "/"
    elif re.match(r"[a-z][a-z0-9+.-]*:", u, re.I) or u.startswith("//"): return u   # external
    frag = ""
    if "#" in u: u, frag = u.split("#",1); frag="#"+frag
    pathpart = u.split("?")[0]
    cands = []
    if pathpart.startswith("/"): cands.append(norm(pathpart))
    else:
        cands.append(norm(pathpart))                                              # root-relative reading
        base = "/" + (page_alias or "") if page_alias else "/"
        cands.append(norm(urllib.parse.urljoin(base if base.endswith("/") else base.rsplit("/",1)[0]+"/", pathpart)))
        cands.append(norm(urllib.parse.urljoin(base+"/", pathpart)))
    for c in cands:
        if c in alias_dest: return alias_dest[c]+frag
        m = re.match(r"/node/(\d+)$", c)
        if m and m.group(1) in node_dest: return node_dest[m.group(1)]+frag
    STATIC=("/gocodegirl","/processing","/mini-course","/thesis","/images","/sites/")
    for c in cands:
        if c.startswith(STATIC): return c.rstrip("/")+("/" if "." not in c.rsplit("/",1)[-1] else "")+frag
    c = cands[0]
    if (c.rstrip("/")+"/") in NEW_URLS: return c.rstrip("/")+"/"+frag
    if c.startswith("/sites/default/files") or c.startswith(("/gocodegirl","/processing","/mini-course","/thesis","/images","/sites/")): return c + (("?"+u.split("?",1)[1]) if "?" in u else "") + frag
    if not pathpart.startswith("/") and "." in pathpart.rsplit("/",1)[-1] and not pathpart.endswith(".html"): return u+frag  # relative file: leave
    unresolved.append((page_alias, u)); return u+frag

def fix_body(h, page_alias, demote):
    h = h.replace("\r\n","\n")
    h = re.sub(r'(href|src)\s*=\s*"([^"]*)"', lambda m: f'{m.group(1)}="{rewrite_url(m.group(2), page_alias)}"', h)
    h = re.sub(r'(<img\b[^>]*?)\sstyle="[^"]*"', r"\1", h)           # let CSS size images
    h = re.sub(r"<(/?)h([1-6])", lambda m: f"<{m.group(1)}h{min(max(int(m.group(2))+demote,2),6)}", h)
    return h.strip()

PANDOC = shutil.which("pandoc")
def to_md(h):
    """HTML fragment -> kramdown-friendly Markdown via pandoc (falls back to raw HTML)."""
    if not PANDOC or not h.strip(): return h
    md = subprocess.run([PANDOC,"-f","html-native_divs-native_spans","-t","gfm-raw_html+pipe_tables","--wrap=none"],
                        input=h, capture_output=True, text=True, check=True).stdout
    md = re.sub(r"\\\n", "  \n", md)          # hard line breaks: backslash -> two spaces (kramdown)
    md = md.replace("\u00a0"," ")
    md = re.sub(r"(?m)^#{1,6}[ \t\u00a0]*$\n?", "", md)   # drop empty headings left over from the old HTML
    return md.strip()

def text_of(h): return html.unescape(re.sub(r"\s+"," ",re.sub(r"<[^>]+>"," ",h))).strip()
def nid_alias(n): return alias.get(n)
def yml(s): return '"' + s.replace("\\","\\\\").replace('"','\\"') + '"'
def datestr(n): return datetime.datetime.fromtimestamp(int(nodes[n]["created"])).strftime("%B %-d, %Y")
def dateiso(n): return datetime.datetime.fromtimestamp(int(nodes[n]["created"])).strftime("%Y-%m-%d")

WORK_NAV = {"/learning-design/intro-computational-thinking/": "Intro to Computational Thinking", "/learning-design/cs1/": "CS1", "/learning-design/cs2/": "CS2",
            "/learning-design/grams-house/": "Gram's House", "/learning-design/mini-course/": "Mini-course",
            "/learning-design/processing-workshops/": "Processing workshops", "/learning-design/learn-python/": "Learn to program with Python",
            "/learning-design/outreach-workshops/": "Outreach workshops"}
WORK_GROUPS = {"courses": ("Academic courses and programs", 10), "games": ("Educational games", 20), "outreach": ("Outreach and workshops", 30)}
for _p in PAGES:
    if _p["kind"]=="work":
        g,base = WORK_GROUPS[_p["category"]]
        _p.update(section="learning", sec_order=base+_p["order"], nav=WORK_NAV.get(_p["dest"], _p["title"]), group=g)

def normalize_headings(text):
    """Rebuild the outline so there are no skipped levels: top-level sections are h2,
    and each deeper heading is one level below its parent (an h4 directly under an h2 becomes an h3)."""
    out=[]; stack=[]; fence=False
    for line in text.split("\n"):
        if line.startswith("```"): fence = not fence
        m = None if fence else re.match(r"^(#{2,6}) (.*)$", line)
        if not m: out.append(line); continue
        orig=len(m.group(1))
        while stack and stack[-1][0]>=orig: stack.pop()
        assigned = stack[-1][1]+1 if stack else 2
        stack.append((orig,assigned))
        out.append("#"*assigned+" "+m.group(2))
    return "\n".join(out)

def render(page):
    out=[]; first_alias=None; srcs=[]
    main_alias = None
    for part in page["parts"]:
        if part[0] in ("main","sec"): srcs.append(part[1])
        elif part[0]=="entries": srcs += part[2]
        elif part[0]=="absorbed": srcs += part[1]
        elif part[0]=="slice": srcs.append(part[1])
    for part in page["parts"]:
        kind=part[0]
        if kind=="main":
            n=part[1]; out.append(to_md(fix_body(body_of(n), nid_alias(n), 0)))
        elif kind=="sec":
            n,head=part[1],part[2]; head = head or html.unescape(nodes[n]["title"])
            out.append(f"## {head}\n\n"+to_md(fix_body(body_of(n), nid_alias(n), 1)))
        elif kind=="entries":
            head,ids=part[1],part[2]
            ids=sorted(ids,key=lambda i:int(nodes[i]["created"]),reverse=True)
            ents=[f"## {head}"]
            for n in ids:
                ents.append(f'<article class="entry" markdown="1">\n\n### {html.unescape(nodes[n]["title"])}\n\n<p class="meta"><time datetime="{dateiso(n)}">{datestr(n)}</time></p>\n\n'+to_md(fix_body(body_of(n), nid_alias(n), 2))+"\n\n</article>")
            out.append("\n\n".join(ents))
        elif kind=="slice":
            n,start,end,skip,dem=part[1:6]; h=body_of(n); assert start in h, f"slice start not found in node {n}"
            i=h.index(start)+(len(start) if skip else 0); j=h.index(end) if end else len(h)
            out.append(to_md(fix_body(h[i:j], nid_alias(n), dem)))
        elif kind=="raw": out.append(to_md(part[1]))
        elif kind=="tail":
            n,marker=part[1],part[2]; dem=part[3] if len(part)>3 else 1; h=bodies[n]; assert marker in h; out.append(to_md(fix_body(h[h.index(marker):], nid_alias(n), dem)))
    text = "\n\n".join(x for x in out if x.strip())
    for a,b in page.get("post",[]): text = re.sub(a,b,text)
    if page.get("h3"): text = re.sub(r"(?m)^## ", "### ", text)
    text = normalize_headings(text)
    return text, srcs

def redirects_for(page, srcs):
    r=[]
    for n in srcs:
        for old in ([f"/{alias[n]}"] if n in alias else []) + [f"/node/{n}"]:
            old=norm(old)
            if old+"/"==page["dest"] or old in REAL or old+"/" in REAL or old+"/" in NEW_URLS: continue
            if n=="14" and page["dest"]!=node_dest["14"]: continue      # node 14 redirects to the overview page, not the industry page
            r.append(old+"/")
    return sorted(set(r))

def write(page):
    body, srcs = render(page)
    title = page["title"] or html.unescape(nodes[srcs[0]]["title"])
    summ = ""
    summ = ""
    for para in re.split(r"\n\s*\n", body):
        para = para.strip()
        if not para or para[0] in "#-*>|<!" : continue
        t = re.sub(r"\[([^\]]*)\]\([^)]*\)", r"\1", para)       # [text](url) -> text
        t = re.sub(r"[*_`\\]", "", re.sub(r"\s+", " ", t)).strip()
        if len(t) > 30:
            summ = t if len(t) <= 220 else t[:220].rsplit(" ",1)[0] + "…"
            break
    summ = SUMMARY_OVERRIDE.get(page["dest"], summ)
    fm = ["---", f"title: {yml(title)}", f"permalink: {page['dest']}"]
    if page["kind"]=="work":
        fm += [f"layout: case-study", f"category: {page['category']}", f"list_page: {'true' if page.get('list_page') else 'false'}", f"order: {page['order']}", f"featured: {'true' if page.get('featured') else 'false'}", f"summary: {yml(summ)}"]
    rd = [] if page.get("no_redirects") else redirects_for(page, srcs)
    if rd: fm += ["redirect_from:"] + [f"  - {x}" for x in rd]
    if page.get("section"):
        fm += [f"section: {page['section']}", f"section_order: {page['sec_order']}", f"nav_title: {yml(page['nav'])}"]
    if page.get("parent"): fm += [f"parent: {page['parent']}"]
    if page.get("group"): fm += [f"group: {yml(page['group'])}"]
    fm += ["generated: true", "source_nodes: [" + ", ".join(srcs) + "]", "---", ""]
    if page["kind"]=="work":
        fname = os.path.join(ROOT,"_learning", page["dest"].strip("/").split("/",1)[1].strip("/")+".md")
    else:
        fname = os.path.join(ROOT,"_pages", page["dest"].strip("/")+".md")
    os.makedirs(os.path.dirname(fname),exist_ok=True)
    open(fname,"w").write("\n".join(fm)+body+"\n")
    return fname

# ---------------------------------------------------------------- run
# render everything first so a failure can never leave the site half-generated
for _p in PAGES: render(_p)

# remove previously generated files only
for f in glob.glob(os.path.join(ROOT,"_pages","**","*.md"),recursive=True)+glob.glob(os.path.join(ROOT,"_learning","*.md")):
    if "generated: true" in open(f).read(2000): os.remove(f)

written=[write(p) for p in PAGES]

# redirects for nodes that are not rendered into a page of their own
rd_pages={}
for n,dst in EXTRA_REDIRECTS.items():
    for old in ([f"/{alias[n]}"] if n in alias else [])+[f"/node/{n}"]:
        old=norm(old)
        if old in REAL or old+"/" in REAL or old+"/" in NEW_URLS or old+"/"==dst: continue
        rd_pages.setdefault(dst,[]).append(old+"/")
# node 27 / 20 aliases: also redirect (their content is split/dropped)
for n in ("27","14"):
    for old in ([f"/{alias[n]}"] if n in alias else []) + ([f"/node/{n}"] if n=="14" else []):
        old=norm(old)
        if old+"/" in NEW_URLS: continue
        rd_pages.setdefault(node_dest[n],[]).append(old+"/")
# alias-only redirect stubs (jekyll-redirect-from supports redirect_to on a page)
os.makedirs(os.path.join(ROOT,"_pages","redirects"),exist_ok=True)
stubs=0
for dst,olds in rd_pages.items():
    for old in sorted(set(olds)):
        fn=os.path.join(ROOT,"_pages","redirects",old.strip("/").replace("/","__")+".md")
        open(fn,"w").write(f"---\npermalink: {old}\nredirect_to: {dst}\ngenerated: true\nsitemap: false\n---\n"); stubs+=1

print(f"wrote {len(written)} pages, {stubs} redirect stubs")
seen=set();
for pa,u in unresolved:
    if (pa,u) in seen: continue
    seen.add((pa,u)); print("UNRESOLVED link on", pa, "->", u)
