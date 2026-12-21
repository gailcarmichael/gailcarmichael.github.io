---
title: "Experience"
permalink: /experience/
redirect_from:
  - /node/14/
  - /node/16/
  - /node/21/
  - /node/22/
  - /node/97/
  - /work/employment/corel/
  - /work/employment/rossvideo/
  - /work/technical/
generated: true
source_nodes: [14, 21, 22, 16, 97]
---
<p>Below is my software development employment history.&nbsp; A list of technical skills as well as details of selected jobs and projects are given via the menu at the left.</p>

<p>It is worth noting that both my <a href="/academic/teaching/">teaching</a> and <a href="/academic/research/">research</a> experience has also contributed to my technical skills.</p>

<h2>Software Development Work Experience</h2>

<p>July 2015 – December 2016<br />
<strong>Software Developer</strong> – <a href="http://shopify.ca/">Shopify</a>, Ottawa, ON</p>

<p>September 2011 - December 2011<br />
<strong>Mobile Web Developer </strong>– Heritage Passages Live Virtual Museum, <a href="http://www.carleton.ca/">Carleton University</a>, Ottawa, ON</p>

<p>May 2007 - August 2007<br />
<strong>Google Summer of Code Participan</strong>t – <a href="http://code.google.com/soc/2007/">Google</a> / <a href="http://inkscape.org/">Inkscape</a></p>

<p>May 2004 – December 2004, May 2006 – September 2006<br />
<strong>Software Developer (Co-op)</strong> – <a href="http://rossvideo.com/">Ross Video</a>, Ottawa, ON<br />
<a href="/experience/">[<em>more info</em>]</a></p>

<p>May 2005 – September 2005, January 2006 – April 2006<br />
<strong>Software Developer (Co-op)</strong> – <a href="http://corel.com/">Corel Corporation</a>, Ottawa, ON<br />
<a href="/experience/">[<em>more info</em>]</a></p>

<h2>Corel Corporation</h2>
<p>I had two non-consecutive work terms at <a href="http://corel.com/">Corel</a> working on the graphics applications team. More specifically, I worked on the text engine of CorelDRAW. This was a very exciting opportunity for me since I have been using DRAW since its early days (Version 3) and enjoy graphics as a hobby.</p>

<p>While at Corel, I worked on bug fixes and new features. Development was done in C++ with Visual Studio. A custom database in Rational ClearQuest was used to track bugs and new feature ideas.</p>

<p>My <a href="/sites/default/files/corelreport.pdf">second work term report</a> at Corel took what was learned in a computer science course, User Interface Architecture, to analyze the usability of DRAW.</p>

<p>During the first work term I spent a lot of time with the RTF import filter. All text imported into Corel eventually passes through this filter before being placed into a drawing. Following are some examples of improvements I made.</p>

<p>First, bulleted lists needed attention. In the following image, on the left side, a list is incorrectly imported before my code changes. The list on the right was imported correctly after the changes.</p>

<p class="rtecenter"><img alt="" src="/sites/default/files/rtf-01.png" /></p>

<p align="left">Another major improvement was to the layout of embedded graphics. In previous versions, the text and graphics imported all together instead of on separate pages as they should have been. Furthermore, the elements of the imported graphics were not grouped together, making them nearly impossible to separate from the other images. The next image shows this situation.</p>

<p class="rtecenter"><img alt="" src="/sites/default/files/rtf-02.png" /></p>

<p align="left">The following image shows the text and graphics laid out across two pages, as they should be, after the code changes.</p>

<p class="rtecenter"><img alt="" src="/sites/default/files/rtf-03.png" /></p>

<p align="left">Other improvements included importing tables and drop caps properly.</p>

<p align="left">The second work term involved better supporting vertical and bidirectional text.</p>

<h2>Ross Video</h2>
<p>I spent three work terms at Ross Video (the first two consecutively) for a total of twelve months. During my first eight months of employment, I contributed to the first beta and first full release of Ross Video's multi-definition live video production switchers. My last work term took place a year and half later when the product was more mature.</p>

<p>My work involved real-time embedded systems programming in C to be run on Linux for Power PC. We developed on Linux workstations. CVS, Bugzilla, and TWiki were integral aspects of our project's management.</p>

<p>Most of my work revolved around two-dimensional video processing, including fade to black, pattern washes, and utility bus effects. The largest project for both terms, however, was the <a href="http://en.wikipedia.org/wiki/Colour_Separation_Overlay">chroma keyer</a>.</p>

<p>During my first term the goal was to finish what a previous co-op student had started. A Ross Video engineer had designed the chroma keyer and implemented the <a href="http://en.wikipedia.org/wiki/Fpga">FPGA</a> portion of it while the student had developed the software (Linux) portion of it. The software portion includes the user interface, controlling the FPGA, and performing important mathematical calculations that define the model used by the FPGA. By the end of my term, we had a fully functional chroma keyer.</p>

<p>When I returned to Ross Video for my last work term, time was allotted to improve the usability of the chroma keyer. I designed a new menu system that included a basic mode, intended to help the user get a good key with fewer, simpler controls. Working with the chroma key's designer, I also helped improve the quality of the key dramatically.</p>

<p>Following is a set of images that demonstrate the use of the chroma key with a still image. First is an image of a woman in front of a blue background that will be cut out. Notice the complicated aspects of the image, such as shadows and transparencies.</p>

<p align="center"><img src="/sites/default/files/ckey-01.png" /></p>

<p align="left">Next is the background that the woman, once cut out, will be layered over top of.</p>

<p align="center"><img src="/sites/default/files/ckey-02.png" /></p>

<p align="left">Finally, the end result.</p>

<p align="center"><img src="/sites/default/files/ckey-03.png" /></p>

<h2>Technical skills</h2>
<p>Visit my <a href="https://github.com/gailcarmichael">personal&nbsp;GitHub</a>.</p>

<h3>Programming Languages</h3>

<p><strong>Ruby</strong>&nbsp;Web development with Rails</p>

<p><strong>Java</strong> Academic implementation projects, course instruction</p>

<p><strong>C/C++</strong> Embedded software for video switchers, text engine for graphics software, computer vision research, academic implementation projects, course instruction</p>

<p><strong>Python</strong> Research project scripting and prototyping, course instruction</p>

<p><strong>Objective C </strong>iOS development</p>

<p><strong>JavaScript</strong> Mobile web development</p>

<p><strong>C#</strong> Game development with Microsoft's XNA Framework</p>

<p><strong>Matlab</strong> Computer vision research</p>

<p><strong>Other Languages</strong> HTML, CSS, XML, Racket, Prolog</p>

<h3><br />
Libraries and Frameworks</h3>

<p><span class="rangySelectionBoundary" id="selectionBoundary_1429107691155_2915156959864561" style="line-height: 0; display: none;">﻿</span><strong>Ruby on Rails</strong>&nbsp;Web development</p>

<p><strong>Processing</strong> Game design prototyping, course instruction</p>

<p><strong>OpenCV</strong> Computer vision research</p>

<p><strong>Microsoft XNA Framework</strong> Game development</p>

<h3><br />
Development Tools</h3>

<p><strong>Development Environments</strong> Visual Studio, Xcode, Eclipse, Matlab</p>

<p><strong>Version Control</strong> SVN, CVS, git</p>

<h2>Later career</h2>

<article class="entry">
<h3>Joining Shopify</h3>
<p class="meta"><time datetime="2015-07-06">July 6, 2015</time></p>
<p>On June 30, I wrapped up my two-year term as a faculty instructor in the <a href="http://scs.carleton.ca">School of Computer Science</a>, <a href="http://carleton.ca">Carleton University</a>.&nbsp; On July 13, I am excited to be joining <a href="http://shopify.com">Shopify</a> as a software developer on the Merchant Analytics team.</p>
</article>

<h2>Earlier technical projects</h2>
<p>Course-era software projects are collected under <a href="/experience/projects/">Selected projects</a>.</p>
