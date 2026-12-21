---
title: Work
permalink: /work/
---
<p class="note">Case studies in learning design and technical enablement. Dev Degree and more recent work are still to come.</p>
<ul class="cards">
{% assign items = site.work | sort: "order" %}
{% for item in items %}
  <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
{% endfor %}
</ul>
