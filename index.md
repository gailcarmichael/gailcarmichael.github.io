---
layout: default
title: Home
---
<section class="hero">
  <h1>Designing learning that helps people build technical skills.</h1>
  <p>I design technical enablement and learning programs, and I come from a computer science education research background.</p>
</section>

<section class="overview" aria-label="Site overview">
  <div class="panel">
    <h2><a href="/learning-design/">Learning Design Portfolio</a></h2>
    <p>Courses, educational games, and outreach programs I have designed and taught.</p>
    <ul>
      <li><a href="/learning-design/#academic-courses-and-programs">Courses and programs</a></li>
      <li><a href="/learning-design/#educational-games">Educational games</a></li>
      <li><a href="/learning-design/#outreach-and-workshops">Outreach and workshops</a></li>
    </ul>
  </div>
  <div class="panel">
    <h2><a href="/education-experience/">Education Experience</a></h2>
    <p>My roles in teaching, learning design, and education programs.</p>
    <ul>
      <li><a href="/education-experience/work-history/">Work history</a></li>
      <li><a href="/education-experience/skills/">Education skills</a></li>
    </ul>
  </div>
  <div class="panel">
    <h2><a href="/technical-experience/">Technical Experience</a></h2>
    <p>My industry background in software development, with skills and earlier technical projects.</p>
    <ul>
      <li><a href="/technical-experience/work-history/">Work history</a></li>
      <li><a href="/technical-experience/skills/">Technical skills</a></li>
      <li><a href="/technical-experience/projects/">Selected projects</a></li>
    </ul>
  </div>
  <div class="panel">
    <h2><a href="/academic/research/">Academic</a></h2>
    <p>The research, publications, and teaching behind my approach to learning.</p>
    <ul>
      <li><a href="/academic/research/">Research</a></li>
      <li><a href="/academic/publications/">Publications</a></li>
      <li><a href="/academic/teaching/">Teaching</a></li>
      <li><a href="/academic/speaking/">Speaking</a></li>
    </ul>
  </div>
</section>

<section class="featured">
  <h2>Featured projects</h2>
  <ul class="cards">
    {% assign featured = site.learning | where: "featured", true | sort: "featured_order" %}
    {% for item in featured %}
    <li><a href="{{ item.url }}"><strong>{{ item.title }}</strong></a><br>{{ item.summary }}</li>
    {% endfor %}
  </ul>
</section>
