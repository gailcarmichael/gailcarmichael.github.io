---
title: "Enabling Splunk's Product Development Methodology"
permalink: /learning-design/product-development-methodology/
layout: case-study
category: enablement
list_page: false
order: 2
featured: false
section: learning
section_order: 6
nav_title: "Product development methodology"
group: "Technical enablement"
summary: "Helping the team that owns a company-wide product development methodology train product managers and technical program managers: stop-gap video updates while the process settled, then a hands-on course with an AI feedback assistant."
---
<p class="note">At Splunk (now part of Cisco), I helped the team that owns our product development methodology enable product managers, technical program managers, and product marketers. That team leads the enablement, and I supported them with learning design, sometimes leading smaller pieces. This page describes the program by type, and leaves out internal names and details.</p>

## The challenge

Product teams follow a phase-gated methodology. At each main gate, a product manager completes a defined set of activities and prepares a deck. For the highest-impact products (the top two of four tiers), they present that deck to an approval committee, which decides whether the product can move on to the next phase.

Getting product managers and technical program managers to follow the methodology had always been a problem at Splunk. Making them aware of the methodology wasn't enough. They also had to see the value in it, so they'd use it well and not treat it as paperwork. There was also a scaling problem. The team that owns the methodology often works one-on-one with product managers in the weeks leading up to an approval meeting, and that doesn't scale to hundreds of people.

On top of that, the methodology was still moving. After the acquisition, Splunk's own process was being brought in line with the parent company's, and the requirements for each gate kept changing along the way.

## "Here's how it's different"

A course on content that's still changing is out of date before it launches. So while the process and its materials settled, we gave people a stop-gap: a short series of updates, one for each of the key gates, explaining what was different from the process people already knew. The team that owns the methodology led it, and I helped plan it and produced the materials.

Each update had the same shape, so people knew what to expect:

- **A two-minute article** with the key changes for that gate
- **A five-minute video** with the highlights, built from recorded interviews and walkthroughs with the process owner
- **A weekly email** to product managers, technical program managers, and their leaders, timed to leadership's own announcements so the two messages reinforced each other
- **A post in a dedicated channel**, which became the home base for questions during the rollout

Everything lived in a learning track on the company's learning platform. The four updates went out over four weeks in April and May 2026. Taking it one gate at a time kept each piece small enough for a busy product manager to catch up in a few minutes.

Once the source of truth settled, the course could be released.

## The course

The course was already underway when the methodology was reworked, so it was put on hold while the team that owns the methodology updated it. When the official documentation moved to a new home, I finished the course against the new sources, and we worked together to launch it. Finishing meant updating it for the new process, including go-to-market work, which now starts at the concept stage instead of late in the game. The goals hadn't changed: point everyone to the official documentation so they know it exists and how to use it, and have them practice the key parts of the process.

A conversation with the process owner settled the scope. Three things people often confuse needed to be taught separately: the framework of gates, the committee that approves some products, and the broader launch process across departments. The course covers the framework only. It also says clearly that a product follows the framework whether or not it goes to the committee, which had been a common source of confusion.

## Learning by doing, with an AI feedback assistant

Learners manage a fictional product, a home network security app, all the way from the first idea to launch. At each gate, they practice writing the parts of the real artifacts that matter most: a value proposition, an ideal customer profile, a pricing strategy, a requirements document, a preview plan, a go-to-market strategy. The exercises are built on the actual templates, so what learners practice is what they'll really produce. Because the same product runs through every gate, each exercise builds on the last.

But practice only helps if you get feedback, and with hundreds of learners, nobody could review every exercise by hand. So I built a feedback assistant. Learners copy a prompt from the course into a chat with the company's internal AI tool, and it turns that chat into a teaching assistant that guides them through thirteen exercises as they work through the course. It reads the current template for each gate, so its feedback stays accurate when the templates change.

I put a lot of thought into how the assistant gives feedback:

- **It's honest.** Every response has to name something to improve, unless the assistant has checked each requirement and found nothing material. It points to the specific part of the template it's comparing against, and it avoids effusive praise, so when something works, it says what works and why.
- **It looks across exercises.** Real artifacts have to agree with each other, so the assistant checks that a learner's customer profile matches their value proposition, and that their business outcomes follow from both.
- **It gives one chance to revise.** After feedback, a learner can submit a revision, and the assistant says plainly whether it improved on the first attempt and which issues are resolved or still open.

I tested the assistant against each exercise before release, and rewrote the prompt as I found problems. Learners can submit their work as pasted text, a document, or a deck, and they're reminded not to share restricted information.

## What I learned

- **When content is changing, enable in the same rhythm.** Small updates tied to each change worked better than one big course that would have been out of date.
- **Pause when you have to.** Holding the course until its content settled avoided building on a moving target.
- **Put the experts on camera.** The people who owned the changes were the most credible people to explain them. It's also a fast way to make content: get them talking about what they know, then use your own expertise to edit it into something useful.
- **Practice needs feedback, and feedback has to scale.** An assistant that reads the current source material and says only what it can support makes hands-on practice possible for hundreds of people.
