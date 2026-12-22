---
title: "Goodbye, Old Faithful: A Kubernetes 101 Text Adventure"
permalink: /learning-design/goodbye-old-faithful/
layout: case-study
category: games
list_page: false
order: 0
featured: false
summary: "A text adventure, played in an AI assistant, that teaches Kubernetes fundamentals to engineers and non-engineers. I designed it with an enablement engineer at Splunk / Cisco, building on my PhD research on emergent stories."
section: learning
section_order: 9
nav_title: "Goodbye, Old Faithful"
group: "Educational games"
---
<p class="note">Goodbye, Old Faithful is a text adventure that teaches the fundamentals of distributed systems and Kubernetes. You play a consultant who helps a small online store retire the one server it runs on. A pony mascot named Buttercup is your guide. It runs inside an AI assistant, takes about one to two hours, and needs no technical background.</p>

## The challenge

A senior Platform leader wanted all Platform developers to have a baseline understanding of Kubernetes. The audience was broader than engineers, so the training also had to work for colleagues without a technical background.

I proposed a story-game format and prototyped it from my own research. The owner and the build plan were in place within a week, and an enablement engineer joined me to build it.

## The design

**A story that returns to its key ideas.** The game builds on my [research on emergent stories](/academic/research/emergentstories/). A fixed main quest carries the learning, and a large pool of optional scenes sits around it. The game chooses which optional scenes to offer so that the key ideas keep coming back at the right moments. A player sees roughly a third to a half of the scenes, so play-throughs differ.

**Six learning objectives.** Four are key, and each has a challenge that levels the player up. Two are supporting and are practised only in optional scenes. The key objectives are:

- Find a capacity limit and a single point of failure in a service, and compare scaling up with scaling out.
- Compare containers with virtual machines, and describe a pod.
- Explain how a cluster responds when a pod is lost, and why data stored only in a pod is lost unless storage is persistent.
- Recommend whether a small company should adopt Kubernetes, weighing its benefits against its costs.

**Four chapters, in order.** The store outgrows its server, a build that works on one laptop fails on another, a migration week goes wrong in four ways, and a board asks whether it was worth it. Each chapter has a teaching scene, then a challenge that opens once the player has practised each sub-idea at least once. Challenges take free-text answers, allow unlimited retries, and vary the case each time. A player who skips every optional scene still meets all four key objectives.

**Facts before decisions.** Real Kubernetes terms are named and defined, and a player can ask the guide to explain at any time. Scenes give the facts before asking for a decision. Practice questions use options built on real misconceptions. Metaphors appear only in optional scenes, where they help an idea land, and never carry a clue or an instruction.

**Nothing is graded in the game.** Progress saves after every scene, and players level up through ranks as they pass challenges. The record of learning is a final quiz on the learning platform. Anyone who already knows Kubernetes can skip the game and take the quiz.

**The AI narrates and the program decides.** A small program keeps track of the player's state, the order of scenes, and the ranking of optional scenes, and it prints the parts of the game that aren't story. The AI assistant narrates the scenes on top of that. This keeps the structure of the learning experience fixed and checkable, including with a simulator that plays a story many times and reports its pacing.

## Launch

The game launched in December 2026 as optional training. By mid-December, 22 engineers had registered for the quiz on their own, 7 had passed, and 13 were in progress. The guide to the game had been viewed 351 times. That is voluntary pull for an optional course, not an assigned audience, so I read it as early interest, not as adoption.

## Making it reusable

The game is built on a framework that separates a story from the engine that plays it. I also created AI authoring skills and ran a workshop, so others can write new stories on the same engine. Two other stories already run on it.

## What I learned

- **Define the outcome, audience, and completion measure before building.** For this game, passing the quiz is what counts as completion.
- **Optional training shows demand, not adoption.** Interest was real but small. Making the game required was discussed and not done, so the next step is working with leaders on who should take it.
