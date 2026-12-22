---
title: "Education Experience"
permalink: /education-experience/
section: education
section_order: 1
nav_title: "Overview"
description: "My roles in teaching, learning design, and education programs."
---
<p class="note">My software development background is under <a href="/technical-experience/">Technical Experience</a>.</p>

My work in teaching, learning design, and education programs spans corporate enablement, program management, university instruction, and community outreach. Since 2016 my roles have all been in this area, building on years of teaching and research in computer science education.

I design backward from learning goals and assessment, and I favour active learning, inclusive classrooms, and research-based practice. My [teaching philosophy](/learning-design/philosophy/) explains these ideas.

## Selected roles

- **Senior Staff Technical Enablement Architect**, P&T Enablement and Engagement, Splunk / Cisco (2022–present), designing onboarding, courses, and programs that enable engineers, product managers, and technical program managers.
- **Senior Technical Educator**, R&D Learning and Development, Shopify (2019–2022), designing engineering onboarding and technical training.
- **Senior Technical Program Manager and Instructor**, Computing Education, Shopify (2016–2018), including leading the design and launch of Dev Degree.
- **Faculty Instructor**, School of Computer Science, Carleton University (2013–2015).

[Read the full work history](/education-experience/work-history/).

## Education skills at a glance

- **Learning design:** backward course design, curriculum for varied audiences, and educational game design.
- **Technical enablement:** teaching programming, running education programs, and training instructors.
- **Program management:** planning and running multi-team learning programs, from timelines to stakeholder updates.
- **AI-assisted learning design:** feedback assistants, and AI that writes within a structure and guidelines I define.
- **Delivery:** active learning, inclusive teaching, and communities of learners and instructors.

[See all education skills](/education-experience/skills/).

## Selected projects

<ul class="cards">
{% assign featured = site.learning | where: "featured", true | sort: "featured_order" %}
{% for item in featured %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

[See the full Learning Design Portfolio](/learning-design/).

## See also

<ul class="cards">
  <li><a href="/technical-experience/"><strong>Technical Experience</strong></a><br>My software development background, skills, and projects.</li>
  <li><a href="/writing/"><strong>Writing</strong></a><br>A selection from my blog on teaching, learning design, outreach, and career.</li>
  <li><a href="/academic/teaching/"><strong>University Teaching Record</strong></a><br>My assignments and courses as a teaching assistant, mentor, and faculty instructor.</li>
</ul>
