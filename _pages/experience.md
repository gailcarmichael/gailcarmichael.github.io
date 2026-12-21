---
title: "Experience"
permalink: /experience/
redirect_from:
  - /node/14/
  - /node/16/
  - /node/21/
  - /node/22/
  - /node/97/
  - /work/
  - /work/employment/corel/
  - /work/employment/rossvideo/
  - /work/technical/
generated: true
source_nodes: [14, 21, 22, 16, 97]
---
Below is my software development employment history.  A list of technical skills as well as details of selected jobs and projects are given via the menu at the left.

It is worth noting that both my [teaching](/academic/teaching/) and [research](/academic/research/) experience has also contributed to my technical skills.

## Software Development Work Experience

July 2015 – December 2016  
**Software Developer** – [Shopify](http://shopify.ca/), Ottawa, ON

September 2011 - December 2011  
**Mobile Web Developer** – Heritage Passages Live Virtual Museum, [Carleton University](http://www.carleton.ca/), Ottawa, ON

May 2007 - August 2007  
**Google Summer of Code Participan**t – [Google](http://code.google.com/soc/2007/) / [Inkscape](http://inkscape.org/)

May 2004 – December 2004, May 2006 – September 2006  
**Software Developer (Co-op)** – [Ross Video](http://rossvideo.com/), Ottawa, ON  
[\[*more info*\]](/experience/)

May 2005 – September 2005, January 2006 – April 2006  
**Software Developer (Co-op)** – [Corel Corporation](http://corel.com/), Ottawa, ON  
[\[*more info*\]](/experience/)

## Corel Corporation

I had two non-consecutive work terms at [Corel](http://corel.com/) working on the graphics applications team. More specifically, I worked on the text engine of CorelDRAW. This was a very exciting opportunity for me since I have been using DRAW since its early days (Version 3) and enjoy graphics as a hobby.

While at Corel, I worked on bug fixes and new features. Development was done in C++ with Visual Studio. A custom database in Rational ClearQuest was used to track bugs and new feature ideas.

My [second work term report](/sites/default/files/corelreport.pdf) at Corel took what was learned in a computer science course, User Interface Architecture, to analyze the usability of DRAW.

During the first work term I spent a lot of time with the RTF import filter. All text imported into Corel eventually passes through this filter before being placed into a drawing. Following are some examples of improvements I made.

First, bulleted lists needed attention. In the following image, on the left side, a list is incorrectly imported before my code changes. The list on the right was imported correctly after the changes.

![](/sites/default/files/rtf-01.png)

Another major improvement was to the layout of embedded graphics. In previous versions, the text and graphics imported all together instead of on separate pages as they should have been. Furthermore, the elements of the imported graphics were not grouped together, making them nearly impossible to separate from the other images. The next image shows this situation.

![](/sites/default/files/rtf-02.png)

The following image shows the text and graphics laid out across two pages, as they should be, after the code changes.

![](/sites/default/files/rtf-03.png)

Other improvements included importing tables and drop caps properly.

The second work term involved better supporting vertical and bidirectional text.

## Ross Video

I spent three work terms at Ross Video (the first two consecutively) for a total of twelve months. During my first eight months of employment, I contributed to the first beta and first full release of Ross Video's multi-definition live video production switchers. My last work term took place a year and half later when the product was more mature.

My work involved real-time embedded systems programming in C to be run on Linux for Power PC. We developed on Linux workstations. CVS, Bugzilla, and TWiki were integral aspects of our project's management.

Most of my work revolved around two-dimensional video processing, including fade to black, pattern washes, and utility bus effects. The largest project for both terms, however, was the [chroma keyer](http://en.wikipedia.org/wiki/Colour_Separation_Overlay).

During my first term the goal was to finish what a previous co-op student had started. A Ross Video engineer had designed the chroma keyer and implemented the [FPGA](http://en.wikipedia.org/wiki/Fpga) portion of it while the student had developed the software (Linux) portion of it. The software portion includes the user interface, controlling the FPGA, and performing important mathematical calculations that define the model used by the FPGA. By the end of my term, we had a fully functional chroma keyer.

When I returned to Ross Video for my last work term, time was allotted to improve the usability of the chroma keyer. I designed a new menu system that included a basic mode, intended to help the user get a good key with fewer, simpler controls. Working with the chroma key's designer, I also helped improve the quality of the key dramatically.

Following is a set of images that demonstrate the use of the chroma key with a still image. First is an image of a woman in front of a blue background that will be cut out. Notice the complicated aspects of the image, such as shadows and transparencies.

![](/sites/default/files/ckey-01.png)

Next is the background that the woman, once cut out, will be layered over top of.

![](/sites/default/files/ckey-02.png)

Finally, the end result.

![](/sites/default/files/ckey-03.png)

## Technical skills

Visit my [personal GitHub](https://github.com/gailcarmichael).

### Programming Languages

**Ruby** Web development with Rails

**Java** Academic implementation projects, course instruction

**C/C++** Embedded software for video switchers, text engine for graphics software, computer vision research, academic implementation projects, course instruction

**Python** Research project scripting and prototyping, course instruction

**Objective C** iOS development

**JavaScript** Mobile web development

**C#** Game development with Microsoft's XNA Framework

**Matlab** Computer vision research

**Other Languages** HTML, CSS, XML, Racket, Prolog

###   
Libraries and Frameworks

﻿**Ruby on Rails** Web development

**Processing** Game design prototyping, course instruction

**OpenCV** Computer vision research

**Microsoft XNA Framework** Game development

###   
Development Tools

**Development Environments** Visual Studio, Xcode, Eclipse, Matlab

**Version Control** SVN, CVS, git

## Later career

<article class="entry" markdown="1">

### Joining Shopify

<p class="meta"><time datetime="2015-07-06">July 6, 2015</time></p>

On June 30, I wrapped up my two-year term as a faculty instructor in the [School of Computer Science](http://scs.carleton.ca), [Carleton University](http://carleton.ca).  On July 13, I am excited to be joining [Shopify](http://shopify.com) as a software developer on the Merchant Analytics team.

</article>

## Earlier technical projects

Course-era software projects are collected under [Selected projects](/experience/projects/).
