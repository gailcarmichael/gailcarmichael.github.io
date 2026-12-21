---
title: "Introduction to Computer Science I and II"
permalink: /work/cs1-cs2/
layout: case-study
order: 7
featured: false
summary: "In this"
redirect_from:
  - /node/35/
  - /node/91/
  - /node/94/
  - /teaching/coursedesign/
  - /teaching/coursedesign/cs1/
  - /teaching/coursedesign/cs2/
generated: true
source_nodes: [35, 94, 91]
---
<p>In this section:</p>

<ul>
	<li><a href="/work/cs1-cs2/">Introduction to Computer Science I</a></li>
	<li><a href="/work/cs1-cs2/">Introduction to Computer Science II</a></li>
	<li><a href="/work/intro-computational-thinking/">Introduction to Computational Thinking for Arts and Social Science Students</a></li>
	<li><a href="/work/learn-python/">Learning to Program With Python</a></li>
	<li><a href="/work/processing-workshops/" title="Create Interactive Art and More! Learn to Program with Processing">One-Day Programming Workshops Using Processing</a></li>
	<li><a href="/work/mini-course/">Computer Science and Games: Just for Girls!</a></li>
</ul>

<h2>CS1</h2>
<p>Our CS1 course has the following calendar description:</p>

<blockquote>
<p>A first course in programming [for B.C.S. students] emphasizing problem solving and computational thinking. Topics include pseudocode, variables, conditionals, iteration, arrays, objects, functions, sorting, searching, and simulation.</p>
</blockquote>

<p>When teaching the major and non-major section of this course, I use <a href="http://processing.org/">Processing</a>.&nbsp; My approach is inspired by previous offerings, but reorganized according to two principles: first, that it is better to introduce the minimum number of concepts at one time so students can become used to each one before complexity is increased; and second, that it is better to introduce concepts in the context of an interesting problem instead of as a sequential laundry list of things to know.&nbsp;&nbsp; Processing is very well suited to these principles because it is possible to make interesting and even complex programs knowing only a few concepts.&nbsp; For example, students can create Pong in their fourth week, knowing only variables, functions, and if statements.</p>

<h3>Learning Objectives</h3>

<p>By the end of the course, the successful student will be able to:</p>

<ul>
	<li>Understand what computer science and computational thinking is.</li>
	<li>Learn how to use Processing to create visual programs of varying types.</li>
	<li>Explain these basic concepts of programming to somebody who has never programmed before:
	<ul>
		<li>instruction sequencing</li>
		<li>data types (integer and floating point numbers, Strings, etc)</li>
		<li>variable declaration, assignment, and usage</li>
		<li>functions</li>
		<li>Booleans and if statements</li>
		<li>loops (for and while)</li>
		<li>nesting</li>
		<li>arrays (one and two dimensional)</li>
		<li>objects as mutable data structures</li>
	</ul>
	</li>
	<li>Solve basic programming problems by working with:
	<ul>
		<li>searching and sorting algorithms</li>
		<li>shared data</li>
		<li>recursion</li>
	</ul>
	</li>
	<li>Develop good programming practices in the areas of:
	<ul>
		<li>breaking a problem down into smaller pieces</li>
		<li>run-time efficiency</li>
		<li>testing</li>
		<li>debugging</li>
		<li>code reuse</li>
	</ul>
	</li>
	<li>Learn to approach programming problems with the following values:
	<ul>
		<li>a desire to experiment</li>
		<li>the confidence to make mistakes and try again</li>
		<li>the instinct to consult documentation and seek solutions yourself before asking for help</li>
	</ul>
	</li>
</ul>

<h3>Topics</h3>

<p>For each topic after the introduction, I demonstrate the Processing example we will work toward.&nbsp; We write code to create the final product together (with some code provided ahead of time), learning new concepts as they are needed.</p>

<ul>
	<li>Introduction: computer science and computational thinking</li>
	<li>Drawing Pictures With Processing: data and variables</li>
	<li>Interactive Painting: functions, switch statement</li>
	<li>Jukebox: Booleans, conditionals</li>
	<li>Sheep AI: while loops, arrays</li>
	<li>Foreign Student Visualization: parallel arrays, Strings, algorithms, objects, recursion</li>
	<li>Set Cover Problem: for loops, object references, object copying, shared data</li>
	<li>Image Processing (bonus topic)</li>
</ul>

<h4>Notes and Code</h4>

<p>The most recent version of notes and code <a href="https://github.com/gailcarmichael/course-designs/tree/master/CS1">can be found on GitHub</a>.&nbsp; Only the most important code examples are included (not small examples illustrating concepts).</p>

<h2>CS2</h2>
<p>Our CS2 course has the following calendar description:</p>

<blockquote>
<p>A second course in programming emphasizing problem solving and computational thinking in an object-oriented language. Topics include abstraction, mutable data structures, methods, inheritance, polymorphism, recursion, program efficiency, testing and debugging.</p>
</blockquote>

<p>Traditionally, the course has focused on object-oriented and Swing GUI programming in Java along with recursion and some other topics as time permits.</p>

<p>However, we've been having some problems with the course.&nbsp; In particular, it was not preparing students sufficiently for what we expected of them in the next course in our sequence: a second year class about systems programming.</p>

<p>In Fall 2014, I tried a new design that I hoped would help provide a better bridge between our CS1 class and the systems class.&nbsp; I have taught both, so I know what is expected of students and what CS2 needs to accomplish.</p>

<p>The central idea of my design is to begin the course with basic C++ and problem solving skills.&nbsp; From there, we add problem solving with arrays, discussing how variables and arrays are stored in memory.&nbsp; We introduce Java with a procedural style, allowing us to begin comparing some of the things that Java does automatically with C++'s more manual approach.&nbsp; After covering object basics and dynamic memory, we slowly transition into studying Java only, covering more advanced object-oriented programming topics.&nbsp; Our central textbooks are <a href="http://www.nostarch.com/thinklikeaprogrammer">Think Like a Programmer</a> and <a href="http://chortle.ccsu.edu/java5/index.html">Introduction to Computer Science Using Java</a>.</p>

<p>The objective of the course is to have students become proficient in Java, so they do not learn a lot of C++.&nbsp; In fact, we use only a minimum of C++ to illustrate that while you make explicit choices in C++, such as whether to pass by value or by reference, these choices are made implicitly for you in Java.&nbsp; In other words, learning C++ is in service of more deeply understanding Java.&nbsp; Translation exercises emphasize differences between the languages, and students are only asked to write simple programs in C++ (more complex programs are written in Java).</p>

<p>We have had enough success with this design to continue it with larger groups of students in Winter 2015.&nbsp; Next fall's cohort of systems programming students will give us a clearer picture of whether the design has been better preparing them for what comes next.</p>

<h4>Learning Objectives</h4>

<p>By the end of the course, the successful student will be able to:</p>

<ul>
	<li>write programs using the basic syntax of two object-oriented languages (C++ and Java) and become proficient in one of these languages (Java), including being able to:
	<ul>
		<li>follow a prescribed programming style</li>
		<li>effectively use development tools including an editor, compiler, and debugger</li>
		<li>employ various debugging strategies</li>
		<li>create simple programs from scratch, including on paper</li>
		<li>proficiently develop a program with medium complexity (100-200 lines) from scratch</li>
	</ul>
	</li>
	<li>approach written problems using general problem solving strategies, including:
	<ul>
		<li>creating a plan</li>
		<li>restating the problem</li>
		<li>dividing the problem into pieces</li>
		<li>starting with what you know</li>
		<li>simplifying the problem</li>
		<li>looking for analogies</li>
		<li>experimenting</li>
	</ul>
	</li>
	<li>understand principles of object-oriented programming, including:
	<ul>
		<li>encapsulation and decoupling</li>
		<li>class versus object behaviour</li>
		<li>inheritance and polymorphism</li>
		<li>interfaces</li>
	</ul>
	</li>
	<li>effectively design objects by breaking a program down into single-purpose, reusable classes that promote data abstraction and encapsulation at the simplest level</li>
	<li>choose the right level of data abstraction by knowing when to use arrays, linked lists, and objects</li>
	<li>understand a basic memory model of software, and that memory is managed manually in some languages and garbage-collected in others</li>
	<li>understand the difference between passing by value versus passing by reference</li>
	<li>problem solve with a recursive approach, and understand the correspondence between recursively defined data and recursion schemes</li>
</ul>

<h4>Topics</h4>

<p>Some of the course is based on the progression of Think Like a Programmer, and some on a more traditional Java OOP course.</p>

<ul>
	<li>Introduction
	<ul>
		<li>Introduction to C++</li>
		<li>Pure Puzzles</li>
	</ul>
	</li>
	<li>Solving Problems With Arrays and Structs
	<ul>
		<li>Arrays and Structs</li>
		<li>Array and Struct Problems</li>
	</ul>
	</li>
	<li>Solving Problems With Dynamic Memory
	<ul>
		<li>Dynamic Memory</li>
		<li>Variable Length Strings</li>
	</ul>
	</li>
	<li>Object-Oriented Basics
	<ul>
		<li>Introduction to Objects</li>
		<li>Java Basics</li>
		<li>Object Behaviour</li>
		<li>References and Linked Lists</li>
		<li>Shallow vs Deep Copying</li>
	</ul>
	</li>
	<li>Solving Problems with Classes
	<ul>
		<li>Goals of Class Use (Encapsulation, Information Hiding, etc)</li>
		<li>Interactive Storytelling App, Separated Presentation Design</li>
		<li>Abstract Data Types</li>
	</ul>
	</li>
	<li>Advanced Object-Oriented Programming
	<ul>
		<li>Hierarchies and Inheritance</li>
		<li>Polymorphism</li>
		<li>Abstract Classes and Interfaces</li>
	</ul>
	</li>
	<li>Event-Driven Programming
	<ul>
		<li>Using Procesing in Java</li>
		<li>Model-View-Controller</li>
	</ul>
	</li>
	<li>Solving Problems With Recursion</li>
</ul>

<h4>Notes and Code</h4>

<p>The most recent version of notes and code <a href="http://github.com/gailcarmichael/course-designs/tree/master/CS2">can be found on GitHub</a>.&nbsp; Please note that I did not include code examples based on those found in Think Like a Programmer.</p>
