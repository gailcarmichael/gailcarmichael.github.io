---
title: "Academic Courses"
permalink: /learning-design/academic-courses/
section: learning
section_order: 20
nav_title: "All courses"
group: "Academic courses"
description: "University courses I have designed and taught."
---
<p class="note">University courses I have designed and taught.</p>

{% assign courses = site.learning | where: "category", "courses" | sort: "order" %}
<ul class="cards">
{% for item in courses %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>

For feedback from students and teaching assistants, see the [teaching feedback](/learning-design/teaching-feedback/).
