---
title: "Comparing Static and Dynamic Suffix Arrays"
permalink: /academic/research/suffixarrays/
redirect_from:
  - /node/47/
  - /research/projects/suffixarrays/
generated: true
source_nodes: [47]
---
<p>In this course project, I was curious about an interesting <a href="http://www-igm.univ-mlv.fr/~lecroq/articles/jda2009.pdf">paper by Salson et al.</a> on dynamic suffix arrays that had been published fairly recently.&nbsp; They showed that in many circumstances, using a dynamic suffix array is better than constantly rebuilding a static one.&nbsp; I wanted to know at what point rebuilding stops making sense since the dynamic structures required much work up front for setup.</p>

<p><em><strong>Special note: </strong>The authors were kind enough to share their code with me for use in my project - thanks so much to all of you!</em></p>

<h3>Conclusions</h3>

<p>The authors of the dynamic suffix array showed that inserting 500 characters into a large body of text is more efficient with their structure than rebuilding a standard suffix array from scratch. They did not, however, include deletions in their tests, nor did they consider the time taken to build the dynamic suffix array before the insertions.</p>

<p>The experiments presented here used a sliding window paradigm to fill both these gaps. It was determined that if the building time is included (in this case, averaged over the number of window slides), the use of dynamic suffix arrays tends to be slower than rebuilding standard suffix arrays from scratch. However, dynamic suffix arrays are superior to the static version when inserting and deleting less than 1000 characters at a time. Based on this, dynamic suffix arrays are well suited to applications that make only small changes to the associated body of text, while static suffix arrays are a better choice when large changes are required often.</p>

<p><strong>Important Note:</strong> It was pointed out that a sliding window is probably not the best choice for benchmarking the data structure as adding suffixes is theoretically speaking the worst-case situation, as mentioned by the authors in <a href="http://www.lifl.fr/~salson/articles/LMS11.pdf">this article</a>.</p>

<h3>Downloads</h3>

<p>A summary of the experimental setup and results can be <a href="/sites/default/files/ComparisonStaticDynamicSuffixArrays.pdf">downloaded as a PDF</a>.</p>
