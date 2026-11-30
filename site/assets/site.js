// Reelity website: language switch, mobile menu, live demo, interactive sections. No tracking; choices stay in this browser.
(function () {
  var root = document.documentElement;
  root.classList.add('js');
  var reduce = window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches;
  var $ = function (sel, el) { return (el || document).querySelector(sel); };
  var $$ = function (sel, el) { return Array.prototype.slice.call((el || document).querySelectorAll(sel)); };

  // ---- language
  var saved = null;
  try { saved = localStorage.getItem('reelity-lang'); } catch (e) { /* storage blocked */ }
  function setLang(lang) {
    root.setAttribute('data-lang', lang);
    root.lang = lang;
    $$('.lang button').forEach(function (b) { b.setAttribute('aria-pressed', String(b.dataset.lang === lang)); });
    try { localStorage.setItem('reelity-lang', lang); } catch (e) { /* storage blocked */ }
  }
  setLang(saved || ((navigator.language || '').toLowerCase().indexOf('bn') === 0 ? 'bn' : 'en'));

  document.addEventListener('DOMContentLoaded', function () {
    // ---- language buttons + mobile menu
    document.addEventListener('click', function (e) {
      var b = e.target.closest('.lang button');
      if (b) setLang(b.dataset.lang);
    });
    var menu = $('.menu'), nav = $('#nav');
    if (menu && nav) {
      menu.addEventListener('click', function () {
        var open = menu.getAttribute('aria-expanded') !== 'true';
        menu.setAttribute('aria-expanded', String(open));
        nav.classList.toggle('open', open);
      });
      nav.addEventListener('click', function (e) {
        if (e.target.closest('a')) { menu.setAttribute('aria-expanded', 'false'); nav.classList.remove('open'); }
      });
    }

    // ---- scroll reveal and count-up
    var revealables = $$('.head, .grid3 > .card, .grid2 > .card, .gates, .levels, .trybox, .gallery figure, details');
    revealables.forEach(function (el) { el.classList.add('rv'); });
    function countUp(el) {
      var end = Number(el.dataset.count), t0 = null;
      if (reduce || !end) { el.textContent = String(end); return; }
      function step(t) {
        if (t0 === null) t0 = t;
        var k = Math.min(1, (t - t0) / 900);
        el.textContent = String(Math.round(end * (1 - Math.pow(1 - k, 3))));
        if (k < 1) requestAnimationFrame(step);
      }
      requestAnimationFrame(step);
    }
    if ('IntersectionObserver' in window) {
      var io = new IntersectionObserver(function (entries) {
        entries.forEach(function (en) {
          if (!en.isIntersecting) return;
          en.target.classList.add('in');
          if (en.target.dataset.count !== undefined) countUp(en.target);
          io.unobserve(en.target);
        });
      }, { threshold: 0.12 });
      revealables.concat($$('[data-count]')).forEach(function (el) { io.observe(el); });
    } else {
      revealables.forEach(function (el) { el.classList.add('in'); });
    }

    // ---- hero live demo: swipe, count, nudge at 80%, block at 100%, start again
    var demo = $('.demo');
    if (demo) {
      var reels = $$('.feed .reel', demo), num = $('[data-reels]', demo), mins = $('[data-min]', demo);
      var island = $('.island', demo), plus = $('.plus', demo), bar = $('[data-meter]', demo), pct = $('[data-pct]', demo), meter = $('.meter', demo);
      var LIMIT = 30, count = 12, idx = 0;
      function paint() {
        num.textContent = String(count);
        mins.textContent = String(Math.round(count * 0.35));
        var p = Math.min(100, Math.round(count / LIMIT * 100));
        bar.style.width = p + '%';
        pct.textContent = String(p);
        meter.classList.toggle('hot', p >= 80);
      }
      function swipe() {
        idx = (idx + 1) % reels.length;
        reels.forEach(function (r) { r.style.transform = 'translateY(' + (-100 * idx) + '%)'; });
        count++;
        paint();
        island.classList.remove('bump'); plus.classList.remove('go');
        void island.offsetWidth;
        island.classList.add('bump'); plus.classList.add('go');
      }
      function tick() {
        if (count === 24 && !demo.classList.contains('show-nudge')) {
          demo.classList.add('show-nudge');
          return setTimeout(function () { demo.classList.remove('show-nudge'); swipe(); setTimeout(tick, 1500); }, 2600);
        }
        if (count >= LIMIT) {
          demo.classList.add('show-block');
          return setTimeout(function () { demo.classList.remove('show-block'); count = 12; paint(); setTimeout(tick, 1500); }, 3600);
        }
        swipe();
        setTimeout(tick, count >= 20 ? 900 : 1300);
      }
      paint();
      if (reduce) { count = 24; paint(); demo.classList.add('show-nudge'); } else { setTimeout(tick, 1200); }
    }

    // ---- five gates: tabs with auto-advance until the visitor takes over
    var gates = $('.gates');
    if (gates) {
      var tabs = $$('[role="tab"]', gates), panels = $$('[role="tabpanel"]', gates), cur = 0, timer = null;
      function show(i, focus) {
        cur = (i + tabs.length) % tabs.length;
        tabs.forEach(function (t, j) { t.setAttribute('aria-selected', String(j === cur)); t.tabIndex = j === cur ? 0 : -1; });
        panels.forEach(function (p, j) { p.hidden = j !== cur; });
        if (focus) tabs[cur].focus();
        var bar2 = $('.prog', tabs[cur]);
        if (bar2) { bar2.style.animation = 'none'; void bar2.offsetWidth; bar2.style.animation = ''; }
      }
      function stopAuto() { gates.classList.remove('auto'); clearInterval(timer); timer = null; }
      tabs.forEach(function (t, i) {
        t.addEventListener('click', function () { stopAuto(); show(i); });
        t.addEventListener('keydown', function (e) {
          if (e.key === 'ArrowRight' || e.key === 'ArrowLeft') { stopAuto(); show(cur + (e.key === 'ArrowRight' ? 1 : -1), true); e.preventDefault(); }
        });
      });
      if (!reduce) {
        gates.classList.add('auto');
        timer = setInterval(function () { show(cur + 1); }, 5000);
        gates.addEventListener('pointerenter', stopAuto, { once: true });
      }
    }

    // ---- restriction levels
    var picks = $$('.lpick [role="radio"]');
    function pickLevel(btn) {
      picks.forEach(function (b) { b.setAttribute('aria-checked', String(b === btn)); b.tabIndex = b === btn ? 0 : -1; });
      var d = btn.dataset;
      [['wait', d.wait, 60], ['strikes', d.strikes, 5], ['lock', d.lock, 12]].forEach(function (m) {
        var el = $('[data-bar="' + m[0] + '"]');
        if (el) el.style.width = Math.round(m[1] / m[2] * 100) + '%';
      });
      ['wait', 'strikes', 'window', 'lock'].forEach(function (k) { var el = $('[data-val="' + k + '"]'); if (el) el.textContent = d[k]; });
    }
    picks.forEach(function (b, i) {
      b.addEventListener('click', function () { pickLevel(b); });
      b.addEventListener('keydown', function (e) {
        if (e.key === 'ArrowRight' || e.key === 'ArrowLeft') {
          var n = picks[(i + (e.key === 'ArrowRight' ? 1 : picks.length - 1)) % picks.length];
          pickLevel(n); n.focus(); e.preventDefault();
        }
      });
    });
    var start = picks.filter(function (b) { return b.getAttribute('aria-checked') === 'true'; })[0];
    if (start) pickLevel(start);

    // ---- try the friction
    var box = $('.trybox');
    if (box) {
      var SENTENCE = 'i choose to keep scrolling', left = $('[data-left]', box), input = $('[data-try="input"]', box), unlock = $('[data-try="unlock"]', box), wait = null;
      var simple = function (s) { return s.toLowerCase().replace(/[^\p{L}\p{N}]+/gu, ' ').trim(); };
      function state(s) { box.dataset.state = s; }
      box.addEventListener('click', function (e) {
        var b = e.target.closest('[data-try]');
        if (!b) return;
        var what = b.dataset.try;
        if (what === 'leave') state('left');
        if (what === 'start') {
          state('wait');
          var n = 10; left.textContent = '10';
          clearInterval(wait);
          wait = setInterval(function () {
            n--; left.textContent = String(n);
            if (n <= 0) { clearInterval(wait); state('type'); input.value = ''; unlock.disabled = true; input.classList.remove('ok'); input.focus(); }
          }, 1000);
        }
        if (what === 'unlock' && !unlock.disabled) state('done');
        if (what === 'reset') { clearInterval(wait); state('blocked'); }
      });
      input.addEventListener('input', function () {
        var ok = simple(input.value) === SENTENCE;
        unlock.disabled = !ok;
        input.classList.toggle('ok', ok);
      });
      input.addEventListener('paste', function (e) { e.preventDefault(); });
    }

    // ---- screenshot lightbox
    var lb = $('.lightbox');
    if (lb && lb.showModal) {
      var big = $('img', lb);
      $$('.zoom').forEach(function (b) {
        b.addEventListener('click', function () {
          var img = $('img', b);
          big.src = b.dataset.full; big.alt = img ? img.alt : '';
          lb.showModal();
        });
      });
      $('.close', lb).addEventListener('click', function () { lb.close(); });
      lb.addEventListener('click', function (e) { if (e.target === lb) lb.close(); });
    }
  });
})();
