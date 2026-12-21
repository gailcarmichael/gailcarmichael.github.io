---
layout: default
title: Home
---
<section class="hero">
  <h1>Designing learning that helps people build technical skills.</h1>
  <p>I design technical enablement and learning programs, and I come from a computer science education research background.</p>
  <p><a class="btn" href="/learning-design/">Explore my learning design work</a></p>
</section>

<section class="featured">
  <h2>Selected learning design work</h2>
  <ul class="cards">
    {% assign featured = site.learning | where: "featured", true | sort: "order" %}
    {% for item in featured %}
    <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
    {% endfor %}
  </ul>
</section>
