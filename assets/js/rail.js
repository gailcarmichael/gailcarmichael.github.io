/* Builds the "On this page" outline from the article's headings and highlights the current one. */
(function () {
  var article = document.querySelector('.prose');
  var nav = document.querySelector('.rail-toc');
  if (!article || !nav) return;
  var all = [].slice.call(article.querySelectorAll('h2[id], h3[id]'))
    .filter(function (h) { return h.textContent.trim().length > 0; });
  var h2 = all.filter(function (h) { return h.tagName === 'H2'; });
  var heads = h2.length >= 2 ? h2 : all;          // use h2s, or h3s when a page has no real h2 structure
  if (heads.length < 3) return;
  var list = nav.querySelector('ul');
  heads.forEach(function (h) {
    var li = document.createElement('li');
    var a = document.createElement('a');
    a.href = '#' + h.id; a.textContent = h.textContent.trim();
    li.appendChild(a); list.appendChild(li);
  });
  nav.hidden = false;
  if (!('IntersectionObserver' in window)) return;
  var links = {};
  [].forEach.call(list.querySelectorAll('a'), function (a) { links[a.getAttribute('href').slice(1)] = a; });
  var current = null;
  var io = new IntersectionObserver(function (entries) {
    entries.forEach(function (e) {
      if (e.isIntersecting) {
        if (current) current.classList.remove('active');
        current = links[e.target.id]; current.classList.add('active');
      }
    });
  }, { rootMargin: '0px 0px -75% 0px' });
  heads.forEach(function (h) { io.observe(h); });
})();
