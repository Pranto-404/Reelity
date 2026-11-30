// Builds site/privacy.html from store/PRIVACY.md (the single source), so the website and the store listing never differ.
// Run from extension/: node scripts/site-privacy.js   (test/site.test.js checks the output is up to date)
'use strict';
const fs = require('fs');
const path = require('path');

const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
const inline = (s) => esc(s)
  .replace(/`([^`]+)`/g, '<code>$1</code>')
  .replace(/\*\*([^*]+)\*\*/g, '<b>$1</b>')
  .replace(/(^|[\s(])_([^_]+)_(?=[\s.,)]|$)/g, '$1<i>$2</i>')
  .replace(/(https:\/\/[^\s<]+[^\s<.,)])/g, '<a href="$1">$1</a>');

function render(md) {
  const out = [];
  let list = false;
  const close = () => { if (list) { out.push('</ul>'); list = false; } };
  for (const raw of md.split(/\r?\n/)) {
    const line = raw.trimEnd();
    if (!line) { close(); continue; }
    if (line.startsWith('# ')) { close(); out.push(`<h1>${inline(line.slice(2))}</h1>`); continue; }
    if (line.startsWith('## ')) { close(); out.push(`<h2>${inline(line.slice(3))}</h2>`); continue; }
    if (line.startsWith('- ')) { if (!list) { out.push('<ul>'); list = true; } out.push(`<li>${inline(line.slice(2))}</li>`); continue; }
    close(); out.push(`<p>${inline(line)}</p>`);
  }
  close();
  return out.join('\n');
}

function build(root) {
  const md = fs.readFileSync(path.join(root, 'store', 'PRIVACY.md'), 'utf8');
  return `<!doctype html>
<html lang="en" data-lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Privacy policy · Reelity</title>
<meta name="description" content="Reelity collects nothing. Everything stays on your device.">
<link rel="icon" href="/assets/favicon.png">
<link rel="stylesheet" href="/assets/style.css">
</head>
<body>
<header class="top"><div class="wrap"><a class="brand" href="/">Reelity</a>
<nav class="nav"><a href="/#how">How it works</a><a href="/install">Install</a><a href="https://github.com/Pranto-404/Reelity">GitHub</a></nav></div></header>
<main class="doc"><div class="wrap">
<!-- generated from extension/store/PRIVACY.md by extension/scripts/site-privacy.js: edit the Markdown, not this file -->
${render(md)}
</div></main>
<footer><div class="wrap"><p class="fine">Reelity · free and open source (MIT) · No cookies, no analytics, no third-party code on this site.</p></div></footer>
</body>
</html>
`;
}

module.exports = { build };
if (require.main === module) {
  const root = path.join(__dirname, '..');
  fs.writeFileSync(path.join(root, '..', 'site', 'privacy.html'), build(root));
  console.log('wrote site/privacy.html');
}
