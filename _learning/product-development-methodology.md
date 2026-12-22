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

Product teams follow a phase-gated methodology. At each gate, a product manager completes a defined set of activities, prepares a deck, and presents it to an approval committee, which decides whether the product can move on to the next phase.

Getting people to follow it had always been a problem at Splunk. Making them aware of it wasn't enough. They also had to see the value in it, so they'd use it well, and not treat it as paperwork. There was also a scaling problem. The team that owns the methodology often works one-on-one with product managers in the weeks leading up to an approval meeting, and that doesn't scale to hundreds of people.

The methodology was also still moving. After the acquisition, Splunk's own process was being brought in line with the parent company's, and the requirements for each gate were changing as it happened. Leadership put the problem plainly: it isn't fair to hold people responsible for following a process they don't know exists.

## "Here's how it's different"

A course on content that's still changing is out of date before it launches. So while the process and its materials settled, we gave people a stop-gap: a short series of updates, one for each of the four gates, explaining what was different from the process people already knew. The team that owns the methodology led it, and I helped plan it and produced the materials.

Each update had the same shape, so people knew what to expect:

- **A two-minute article** with the key changes for that gate
- **A five-minute video** with the highlights, built from recorded interviews and walkthroughs with the process owner, so the person who made the decisions explained them
- **A weekly email** to product managers, technical program managers, and their leaders, timed to leadership's own announcements so the two messages reinforced each other
- **A post in a dedicated channel**, which became the home base for questions during the rollout

Everything lived in a learning track on the company's learning platform, where people were enrolled automatically and anyone else could self-enroll. The four updates went out over four weeks in April and May 2026. Taking it one gate at a time kept each piece small enough for a busy product manager to catch up in a few minutes.

Once the source of truth settled, the course could be released.

## The course

The course had been in progress since before the methodology was reworked, and it was paused while the owning team updated it. When the official documentation moved to a new home, with the deck templates as the source of truth, I finished the course against those new sources, and we worked together to launch it. The goals hadn't changed: point everyone to the official documentation so they know it exists and how to use it, and have them practice the key parts of the process.

I started with a gap analysis, comparing every lesson against the current process and the real templates. It found two big problems. The course sent learners to pages that were being retired, so every one of those prompts needed a new destination. It also still taught the old shape of the process, with go-to-market work concentrated late, when it now starts at the concept stage.

A conversation with the process owner settled the scope. Three things people often confuse needed to be taught separately: the framework of gates, the committee that approves some products, and the broader launch process across departments. The course covers the framework only. It also says clearly that a product follows the framework whether or not it goes to the committee, which had been a common source of confusion.

**Learning by doing.** Learners manage a fictional product, a home network security app, all the way from the first idea to launch. At each gate, they practice writing the parts of the real artifacts that matter most: a value proposition, an ideal customer profile, a pricing strategy, a requirements document, a preview plan, a go-to-market strategy. The exercises are built on the actual templates, so what learners practice is what they'll really produce. Because the same product runs through every gate, each exercise builds on the last.

## The AI feedback assistant

Practice only helps if learners get feedback, and with hundreds of learners, nobody could review every exercise. So I built a feedback assistant. Learners copy a prompt from the course into a chat with the company's internal AI tool, and it turns that chat into a teaching assistant that guides them through thirteen exercises as they work through the course.

How it works matters as much as what it does, so I designed it carefully:

- **It reads the current templates.** Before each exercise, the assistant retrieves the real template for that gate from the shared document library. When the templates change, its feedback changes with them, without rewriting the prompt.
- **It only claims what it has read.** It may state what a template contains only if it retrieved that text, and it quotes only wording that appears in what it retrieved. If a learner disagrees with its feedback, it rereads the template before responding, and it concedes only when the text supports the learner. If it can't get the template, it tells the learner so, and says its feedback relies on general knowledge.
- **It gives useful, honest feedback.** Every response has to name something to improve, unless it has checked each requirement and found nothing material. Feedback points to the specific part of the template it's comparing against and names one to three concrete improvements, not a long list. It's told not to use effusive praise, so when something works, it says what works and why.
- **It looks across exercises.** Real artifacts have to agree with each other, so the assistant checks that a learner's customer profile matches their value proposition, and that their business outcomes follow from both.
- **It gives one chance to revise.** After feedback, a learner can submit a revision, and the assistant says plainly whether it improved on the first attempt and which issues are resolved or still open.
- **It sets the pace.** After each exercise, it tells learners to go back to the course and return when they're ready, instead of rushing them into the next one.
- **It's accurate about who the process applies to.** The assistant mentions the approval committee only for the products that go to it, because the framework applies to every product.

I tested the assistant against each exercise before release, and rewrote the prompt as I found problems. Learners can submit their work as pasted text, a document, or a deck, and they're reminded not to share restricted information.

## What I learned

- **When content is changing, enable in the same rhythm.** Small updates tied to each change worked better than one big course that would have been out of date.
- **Pause when you have to.** Holding the course until its content settled was frustrating, but it avoided building on a moving target.
- **Put the experts on camera.** The people who owned the changes were the most credible people to explain them.
- **Practice needs feedback, and feedback has to scale.** An assistant that reads the current source material and says only what it can support makes hands-on practice possible for hundreds of people.
