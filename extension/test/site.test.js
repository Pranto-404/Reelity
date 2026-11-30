// The website (site/) must keep the privacy promise: no third-party code, no inline scripts or styles (strict CSP),
// and the privacy page must match store/PRIVACY.md.
'use strict';
const test = require('node:test');
const assert = require('node:assert');
const fs = require('fs');
const path = require('path');
const { build } = require('../scripts/site-privacy.js');

const root = path.join(__dirname, '..');
const site = path.join(root, '..', 'site');
const pages = fs.readdirSync(site).filter((f) => f.endsWith('.html'));

test('privacy page is generated from store/PRIVACY.md', () => {
  assert.strictEqual(fs.readFileSync(path.join(site, 'privacy.html'), 'utf8'), build(root),
    'run: node scripts/site-privacy.js');
});

test('site pages load nothing from other origins and have no inline code', () => {
  for (const f of pages) {
    const html = fs.readFileSync(path.join(site, f), 'utf8');
    assert.ok(!/<(script|link|img|iframe)[^>]+(src|href)="https?:/i.test(html), `${f}: external resource`);
    assert.ok(!/<script(?![^>]*\bsrc=)[^>]*>/i.test(html), `${f}: inline script`);
    assert.ok(!/\sstyle="/i.test(html), `${f}: inline style attribute (blocked by the CSP)`);
    assert.ok(!/\son[a-z]+="/i.test(html), `${f}: inline event handler`);
  }
});

test('site sends a strict content security policy', () => {
  const cfg = JSON.parse(fs.readFileSync(path.join(site, 'vercel.json'), 'utf8'));
  const csp = cfg.headers.flatMap((h) => h.headers).find((h) => h.key === 'Content-Security-Policy').value;
  assert.match(csp, /default-src 'none'/);
  assert.match(csp, /connect-src 'none'/);
  assert.ok(!/unsafe-inline|unsafe-eval|https?:/.test(csp), 'no unsafe or remote sources');
});
