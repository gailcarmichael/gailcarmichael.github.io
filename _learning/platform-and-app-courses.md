---
title: "Platform and App Development Courses for Engineers"
permalink: /learning-design/platform-and-app-courses/
layout: case-study
category: enablement
list_page: false
order: 3
featured: true
featured_order: 3
section: learning
section_order: 7
nav_title: "Platform and app courses"
group: "Technical enablement"
summary: "Two self-paced course programs that teach engineers a data platform and how to extend it with apps, built by repackaging customer training for an engineering audience."
---
<p class="note">At Splunk (now part of Cisco), I designed two programs to teach engineers how the company's data platform works and how to build apps that extend it. I built the platform foundations courses and the app model course, and supported an intern who built a third. This page describes the programs by type and leaves out internal names and details.</p>

## The challenge

A learning needs analysis for the engineering organization turned up two related needs. Engineers on a team about to integrate their products with the data platform were new to it, and they needed to learn it from a user's point of view. Security engineers already built apps on the platform, but they had gaps in how it really works.

The company already had customer training on the platform, and the first team wanted to learn quickly, so it made sense to build on it. But those courses are tactical and written for a general audience, not engineers. Engineers prefer building something over watching videos. And like everyone else, they told us they struggle to find time for self-paced courses, even ones they want to take.

## Platform foundations

I repackaged the customer training and public documentation into five topic-based courses designed for engineers: a short level-setting introduction, getting data in, the search language, dashboards and visualizations, and how the platform is deployed and how search works underneath. I designed and built all five in 2023.

A few decisions shaped the design:

- **Reframe around problems.** Instead of walking through features, each course sets practical scenarios and introduces concepts as they're needed to solve them. That's how engineers think.
- **Keep the labs, drop the lectures.** I borrowed the hands-on labs, quiz questions, and videos that worked, and cut the rest.
- **Active, not passive.** Learners predict what a search will return before running it, sort the parts of a search pipeline, and draw the path data takes through a deployment before comparing it to a sample solution.
- **Standalone, in any order.** Engineers can take just what they need. Two sessions from engineering onboarding serve as the on-ramp.
- **Release as ready.** Courses went out as they were finished, about two sprints each.

I also set up a formal relationship with the team behind the original training, so we could share material and ideas back and forth.

## Extending the platform with apps

The second program teaches engineers how to build apps that extend the platform. It has two audiences: engineers new to the platform, and engineers who already build apps and need to fill gaps. So the courses are modular, and the background material can be skipped by people who already know it.

Before designing anything, I interviewed engineers who build apps, a former developer-support specialist, and people from the target audience. They described the same stumbling blocks: working out what an app even is, setting up a build environment, and not knowing which parts of an app run where once the platform spans more than one server. Little of that is documented. It lives in people's heads, so their stories shaped the course topics.

To make the app model concrete, that course includes recorded case studies. I interviewed engineers behind different kinds of apps around the company, asking how their app uses each part of the model, what they'd do differently, and what advice they'd give. I built that course, and I supported an intern who created the one on starting a new app, helping them incorporate beta-tester feedback and launch it. We stopped at those two because we didn't see a strong enough demand signal for more.

## Getting people to finish

Self-paced courses are easy to put off when you're busy, so I planned delivery supports for each course: time blocked off to work through it with peers, a discussion channel staffed with experts during those hours, a live sync afterward, and a note to learners' managers when they finish. We tried this once or twice, and engagement was low.

## Results

Each foundations course has up to 260 completions, and each app course up to 96, as of December 2026. These counts leave out the optional background material in both programs.

## What people said

In the survey sent to new engineers 45 days into their jobs, one wrote that these two programs were among the most useful courses they'd taken:

> … I think these two provide a lot of valuable technical details and hands-on app creation was great

## What I learned

- **Don't build what already exists. Adapt it.** Customer training gave us a head start, and the work was in choosing what to keep and reshaping it for a different audience.
- **Test your delivery assumptions.** I expected peer sessions and expert help to drive completion, but engagement was low. Standalone courses people can take whenever they have time mattered more than the scheduled extras.
- **Wait for a demand signal.** We stopped at the courses people actually wanted, rather than finishing a plan.
