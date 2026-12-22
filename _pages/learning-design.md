---
title: Learning Design Portfolio
permalink: /learning-design/
section: learning
section_order: 1
nav_title: "Overview"
description: "Courses, games, and outreach programs I have designed and taught."
---
<p class="note">Selected projects: courses, games, and programs I have designed and taught. To see how I approach this work, read my <a href="/learning-design/philosophy/">teaching philosophy</a>, or see what <a href="#feedback">participants have said</a>.</p>

{% assign enablement = site.learning | where: "category", "enablement" | sort: "order" %}
{% assign courses = site.learning | where: "category", "courses" | sort: "order" %}
{% assign games = site.learning | where: "category", "games" | sort: "order" %}
{% assign outreach = site.learning | where: "category", "outreach" | where: "list_page", false | sort: "order" %}
{% assign outreach_all = site.learning | where: "list_page", true | first %}

## Industry enablement
<ul class="cards">
{% for item in enablement %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

## Educational games
<ul class="cards">
{% for item in games %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

## Academic courses
<ul class="cards">
{% for item in courses %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

## Outreach and workshops
<ul class="cards">
{% for item in outreach %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

{% if outreach_all %}Looking for more? See the [full list of outreach workshops and events]({{ outreach_all.url }}).{% endif %}

## Feedback
<ul class="cards">
  <li><a href="/learning-design/enablement-feedback/"><strong>Technical enablement feedback</strong></a><br>What engineers, interns, and employees said about the onboarding, workshops, and courses I have designed and taught.</li>
  <li><a href="/learning-design/outreach-feedback/"><strong>Outreach feedback</strong></a><br>What students, camp counselors, and supervisors said about my outreach workshops, camps, and mini-course.</li>
  <li><a href="/learning-design/teaching-feedback/"><strong>Teaching feedback</strong></a><br>What students and teaching assistants said about my university courses and my work as a TA mentor.</li>
  <li><a href="/learning-design/colleague-feedback/"><strong>Colleague feedback</strong></a><br>What colleagues, stakeholders, and leaders said about working with me on enablement and learning design.</li>
</ul>
