// Language switch (English / Bangla). The choice is kept only in this browser.
(function () {
  var root = document.documentElement;
  var saved = null;
  try { saved = localStorage.getItem('reelity-lang'); } catch (e) { /* storage blocked */ }
  var start = saved || ((navigator.language || '').toLowerCase().indexOf('bn') === 0 ? 'bn' : 'en');
  function set(lang) {
    root.setAttribute('data-lang', lang);
    root.lang = lang;
    document.querySelectorAll('.lang button').forEach(function (b) { b.setAttribute('aria-pressed', String(b.dataset.lang === lang)); });
    try { localStorage.setItem('reelity-lang', lang); } catch (e) { /* storage blocked */ }
  }
  set(start);
  document.addEventListener('click', function (e) {
    var b = e.target.closest('.lang button');
    if (b) set(b.dataset.lang);
  });
})();
