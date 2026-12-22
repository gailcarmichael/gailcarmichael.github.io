---
title: "Platform and App Development Courses for Engineers"
permalink: /learning-design/platform-and-app-courses/
layout: case-study
category: enablement
list_page: false
order: 3
featured: false
section: learning
section_order: 7
nav_title: "Platform and app courses"
group: "Technical enablement"
summary: "Two self-paced course programs that teach engineers a data platform and how to extend it with apps, built by repackaging customer training for an engineering audience and wrapping it in a delivery model that gets people to finish."
---
<p class="note">At Splunk (now part of Cisco), my team designed two programs to teach engineers how the company's data platform works and how to build apps that extend it. I designed both programs, built the platform foundations courses and the app model course, and supported an intern who built a third. This page describes the programs by type, and leaves out internal names and details.</p>

## The challenge

A learning needs analysis for the engineering organization turned up two related needs. Engineers on a team about to integrate their products with the data platform were new to it, and they needed to learn it from a user's point of view before they could extend it well. Security engineers already built apps on the platform, but they had gaps in how it really works.

The company already had customer training on the platform, and the first team wanted to learn as soon as possible, so it made sense to build on it. But those courses are tactical, explaining how to do a large number of things, and they're written for a general audience, not engineers. Engineers tend to prefer building something over watching videos. And just like everyone else, they told us they struggled to find time for self-paced courses, even ones they wanted to take.

## Platform foundations

For the first program, we repackaged the customer training and public documentation into a set of topic-based courses designed for engineers. Each one after the introduction covers a single topic: getting data in, the search language, dashboards and visualizations, and how the platform is deployed and how search works underneath. I designed and built all five in 2023, starting with a short level-setting introduction.

A few decisions shaped the design:

- **Reframe around problems.** Instead of walking through features, each course sets practical scenarios and introduces concepts as they're needed to solve them. That's how engineers think.
- **Keep the labs, drop the lectures.** We borrowed the hands-on labs, quiz questions, and videos that worked, and cut the rest.
- **Active, not passive.** The labs are scaffolded but not hand-held. Learners predict what a search will return before running it, sort the parts of a search pipeline, and match platform components to their roles. In one course they use a slide deck to draw the path data takes through a deployment, then compare it to a sample solution.
- **Standalone and in any order.** Each course can be taken on its own, with suggested prerequisites, so engineers can take just what they need. Two sessions from the engineering bootcamp serve as the on-ramp.
- **Release as ready.** We didn't wait for the whole program. Courses went out as they were finished, about two sprints each.

We planned a few more courses, on fields and knowledge objects, but stopped when the five we had proved a good enough foundation.

We also set up a formal relationship with the team behind the original training, so that we could share material and ideas back and forth.

## Extending the platform with apps

The second program teaches engineers how to build apps that extend the platform. We designed it to run from understanding the app model through building a complete app with a backend and user interface. We built the first two courses, one on the app model and one on starting a new app. We held off on frontend and backend courses because we didn't see a strong enough signal of demand.

Before designing anything, we interviewed engineers who build apps on the platform, a former developer-support specialist, and people from the target audience. They described the same stumbling blocks: working out what an app even is, setting up a build environment, and not knowing which parts of an app run where once the platform is spread across more than one server. That last gap is rarely documented, and a lot of what engineers need to know lives in people's heads. Their stories shaped the course topics and the gotchas we chose to cover.

The design is hands-on throughout, since the best learning is active, and in this case that means writing code for real apps. The program has two audiences with different starting points: engineers who are new to the platform, and engineers who already build apps and need to fill gaps. So the courses are modular, and the background course, which reuses one from the first program, can be skipped by people who already have the knowledge.

To make the app model concrete, the first course includes recorded case studies. I interviewed engineers behind different kinds of apps around the company, asking each how their app uses every part of the model, what they'd do differently, and what advice they'd give. I built that course, and I supported an intern in creating the one on starting a new app, helping them incorporate beta-tester feedback and launch it.

## Getting people to finish

Self-paced courses are easy to put off when you're busy, so I treated delivery as part of the design and planned a set of supports for each course:

- Time blocked off on calendars to work through the course with peers
- A discussion channel, staffed with subject matter experts during those hours
- A live sync afterward to compare notes and ask the experts what's left
- A note to learners' managers when they finish, so the effort gets noticed

We tried this once or twice, and engagement was low.

## Results

Completions as of December 2026, counting only the courses that make up each program and not the optional background material:

| Program | Course | Completions |
| --- | --- | --- |
| Platform foundations | Introduction | 259 |
| | Getting data in | 168 |
| | Intro to search and the search language | 113 |
| | Visualizations and dashboards | 86 |
| | Platform architecture and search under the hood | 186 |
| Extending the platform with apps | App model | 96 |
| | Starting a new app | 47 |

## What people said

In the survey sent to new engineers 45 days into their jobs, one wrote that these two programs were among the most useful courses they'd taken:

> … I think these two provide a lot of valuable technical details and hands-on app creation was great

## What I learned

- **Don't build what already exists. Adapt it.** Customer training gave us a head start, and the work was in choosing what to keep and reshaping it for a different audience.
- **Design the delivery, but test it.** I expected peer sessions and expert help to drive completion, but engagement was low. Standalone courses that people can take whenever they have time matter more than the scheduled extras.
- **Wait for a demand signal.** We stopped at the courses people actually asked for, rather than finishing a plan.
