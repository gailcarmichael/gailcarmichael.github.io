---
title: "Goodbye, Old Faithful: A Kubernetes 101 Text Adventure"
permalink: /learning-design/goodbye-old-faithful/
layout: case-study
category: games
list_page: false
order: 0
featured: true
featured_order: 1
summary: "A text adventure, played in an AI assistant, that teaches Kubernetes fundamentals to engineers and non-engineers. I built it with an enablement engineer at Splunk / Cisco, using AI on top of my PhD research on emergent stories."
section: learning
section_order: 9
nav_title: "Goodbye, Old Faithful"
group: "Educational games"
---
<p class="note">Goodbye, Old Faithful is a text adventure that teaches the fundamentals of distributed systems and Kubernetes. You play a consultant who helps a small online store retire the one server it runs on. A pony mascot named Buttercup is your guide. It runs inside an AI assistant, takes about one to two hours, and needs no technical background.</p>

## The challenge

A senior engineering leader wanted every developer in their organization to have a baseline understanding of Kubernetes. The audience was broader than engineers, so the training also had to work for colleagues without a technical background.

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

**Nothing in the game is graded.** Progress saves after every scene, and players level up through ranks as they pass challenges. The record of learning is a final quiz in the company's learning system. Anyone who already knows Kubernetes can skip the game and take the quiz.

## How I used AI

I pointed an AI coding assistant at the code and papers from my PhD research on [coherent emergent stories](/academic/research/emergentstories/) and asked it to adapt that framework for shorter, learning-based games.

**A strong structure to write inside.** A story lives in one structured data file, and every scene is a small piece of it with tags for the characters, themes, and ideas it features. A validator catches mechanical problems, such as a scene that can never open or a learning objective with a vague verb. I wrote the learning objectives first and checked each against a rubric: an observable verb, a specific level of mastery, and a match to real use.

**Guidelines for the story and the learning.** The framework comes with an authoring guide that marks the steps that stay with a person: choosing what the story teaches, judging whether the facts are accurate, and deciding whether the result is any good. Playtesting added more rules. A joke never carries a clue, and directions to the narrator are written as instructions, so it doesn't read them aloud as if they were facts in the story.

**The result.** Given that structure and those guidelines, the assistant wrote a story that held together. The cast, the setting, and the rules for what exists at each stage stayed consistent from chapter to chapter, and simulated players reached the ending every time. Because each scene is a separate piece, we could keep editing it well afterward, a scene at a time. A colleague partway through the game wrote, "Great job on the story and interaction."

**The program decides, and the AI narrates.** A small program tracks the player's state, the order of scenes, and the ranking of optional scenes, and it prints the parts of the game that aren't story. The assistant narrates the scenes on top of that. In my original research engine, I had to write every scene and line of dialogue by hand. Here I can mix the two: the assistant can generate scene text where I allow it, but the structure never depends on it. In early playtests the narrator improvised layout and sometimes leaked its own instructions. Each time, we moved that decision into the program, so the structure of the learning experience stays fixed and checkable. A simulator also plays a story many times and reports its pacing.

## Making it reusable

The game is built on a framework that separates a story from the engine that plays it. I also created AI authoring skills and ran a workshop, so others can write new stories on the same engine. Two other stories already run on it.

## What I learned

- **Give the AI structure, and keep the decisions that need judgment.** A researched structure and clear guidelines mattered more than prompting. I decided what the game teaches and checked the facts.
- **Move decisions out of the AI wherever a program can make them.** Each time the narrator varied something that should have been fixed, the fix was to take the decision away from it.
