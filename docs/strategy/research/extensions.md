# Competitor research: browser extensions for short-video habits

Research date: 29 November 2026. Scope: every notable desktop **browser extension** that counts, limits, hides or blocks YouTube Shorts, Instagram Reels, TikTok and Facebook Reels, plus the general site blockers, mindful-pause tools and time trackers people use for the same job.

Method: public sources only. Chrome Web Store (CWS) listings, Firefox Add-ons (AMO) listings and the AMO public API (`/api/v5/addons/addon/<slug>/`, which returns daily users, ratings, permissions and licence), AMO review feeds, GitHub READMEs, vendor sites and third-party reviews. Nothing was installed and no code was decompiled. Features are reverse-engineered from listings, permissions and reviews.

How to read the numbers:
- **CWS users** are the store's rounded install counts. **AMO users** are average daily users. They are not comparable with each other.
- Ratings are "average (count)".
- Some CWS pages would not load for automated fetching (DF Tube, ShortsBlocker.app, UnTrap, ScreenZen, Opal, SocialFocus on Chrome). For those, figures come from search snippets or other stores and are marked *(snippet)* or *(unverified)*.
- "Declares no data collected" means the developer's own CWS/AMO declaration. It is not an audit.

Reelity as the baseline (from `extension/README.md` and source): counts reels and seconds on YouTube Shorts, Instagram Reels, TikTok and Facebook Reels; live counter island; dashboard (7/30/90 days, per-app split, weekday-by-hour map, plain-language observations, weekly comparison); daily limits in reels and/or minutes, 80% heads-up, reminder every N reels, breathing pause, greyscale; per-app blocker with wait + typed sentence, 5-minute break, three restriction levels, strikes then lockout, focus timer, schedules, hard daily limit, Shorts opened as normal videos; JSON/CSV export; permissions `storage` + `alarms` on four hosts; no network. Not yet in any store (sideload only). It does **not** hide Shorts shelves or Reels tabs inside feeds; it acts on reel pages.

---

## 1. Feature matrix

Legend: ✓ = yes · ~ = partial / limited / paid only · ✗ = no · ? = not determinable from public info.

The matrix is split into two tables with the same rows so it stays readable.

### 1A. Reel, feed and YouTube-focused extensions

Columns: **RL** Reelity · **UH** Unhook · **UT** UnTrap for YouTube · **DF** DF Tube · **BT** BlockTube · **RYS** Remove YouTube Shorts (mgngbg…) · **NFE** News Feed Eradicator · **UD** UnDistracted · **SF** SocialFocus · **SB** ScrollBlock · **FT** FocusTube · **WH** WallHabit · **RI** RelockIn · **RC** ReelCounter · **BX** Brainrot Tax · **AG** Antigram · **uBO** uBlock Origin Shorts filter lists

| Group | Feature | RL | UH | UT | DF | BT | RYS | NFE | UD | SF | SB | FT | WH | RI | RC | BX | AG | uBO |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Tracking | Counts individual reels/Shorts | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (consecutive Shorts for nudge) | ~ (blocked count) | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ |
| Tracking | Time spent on short video (not just site time) | ✓ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ~ (site time) | ✗ | ✗ | ~ (site usage stats) | ✓ | ✗ | ✗ | ✗ |
| Tracking | Live on-page counter / overlay | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Tracking | Per-platform breakdown | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ | ~ | ✗ | ~ | ✓ | ✗ (combined) | ✗ | ✗ |
| Hiding | Hides Shorts/Reels entry points in feeds | ✗ | ✓ | ✓ | ~ (pre-Shorts era) | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ |
| Hiding | Stops reel pages (full-page block) | ✓ | ✗ | ~ | ✗ | ~ | ? | ✗ | ✓ (site block) | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ (focus mode) | ~ (quiz wall) | ✓ | ✗ |
| Hiding | Opens Shorts as normal videos (redirect) | ✓ | ✗ | ? | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✓ | ? | ~ | ? | ✗ | ✗ | n/a | ✗ |
| Hiding | Hides home feed / recommendations | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ~ |
| Hiding | Keyword / channel filtering | ✗ | ✗ | ✓ | ✗ | ✓ | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (AI-channel list) | ✗ | ✗ | ✗ | ~ (custom filters) |
| Friction | Wait / countdown before continuing | ✓ | ✗ | ✓ (opening delay) | ✗ | ✗ | ? | ✗ | ? | ✗ | ✗ | ~ (warn level) | ✓ (hold 10–300 s) | ~ | ✗ | ✗ | ✗ | ✗ |
| Friction | Typed sentence / text challenge | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (challenge, type unclear) | ✗ | ✗ | ✗ | ✗ |
| Friction | Breathing / mindful pause | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (binge breaks) | ~ (break reminder) | ✗ | ✗ | ✗ |
| Friction | Puzzle / quiz / effort challenge | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✓ (trivia) | ✗ | ✗ |
| Friction | Timed break window after an override | ✓ (5 min) | ✗ | ? | ✗ | ✗ | ✗ | ✓ (snooze) | ? | ✗ | ✗ | ✓ (break timer) | ✓ (5 min–8 h) | ✓ (extra time) | ✗ | ~ (1 snooze/day, Pro) | ✗ | ✗ |
| Scheduling | Schedules (active hours) | ✓ | ✗ | ✓ | ✗ | ✗ | ? | ✗ | ? | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ~ (Pro focus hours) | ✗ | ✗ |
| Scheduling | Focus timer / lockdown session | ✓ | ✗ | ✓ | ✗ | ✗ | ~ (Focus Lock) | ✗ | ? | ✗ | ✗ | ✓ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ |
| Limits | Daily time limit | ✓ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ? | ✗ | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ |
| Limits | Daily count limit (N reels) | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ (every 10) | ✗ | ✗ |
| Limits | Reminder every N reels / screens | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (8) | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ |
| Limits | Hard limit (cannot dismiss) | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (until tomorrow) | ✓ (strict level) | ✗ | ~ | ✓ | ~ (quiz) | ✓ | ✗ |
| Insights | History dashboard with charts | ✓ | ✗ | ✗ | ✗ | ✗ | ~ ("habit tracking") | ✗ | ✗ | ✗ | ✗ | ~ (local stats) | ✗ | ✓ | ✓ | ~ (7-day history, streaks) | ✗ | ✗ |
| Insights | Hour-of-day / pattern view | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✗ |
| Insights | Plain-language observations / weekly comparison | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✗ |
| Insights | Export of data (CSV/JSON) | ✓ | ✗ | ~ (settings) | ✗ | ~ (settings) | ✗ | ✗ | ✗ | ~ (settings) | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | n/a |
| Customisation | Fine-grained per-element toggles | ~ (per app) | ✓ | ✓ (200+) | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ (40+) | ✗ | ~ (Pro) | ✓ | ✓ |
| Customisation | Greyscale / visual dampening | ✓ | ✗ | ✓ (grey/blur thumbnails) | ✗ | ✗ | ~ (themes) | ✗ | ✗ | ~ (hide thumbnails) | ✗ | ✗ | ✗ | ✗ | ~ (colour warning) | ✗ | ✗ | ✗ |
| Customisation | Dark mode for own UI | ✓ (system) | ? | ? | ✗ | ? | ✓ | ? | ? | ✓ | ? | ? | ? | ? | ? | ? | ? | n/a |
| Sync/accounts | Works with no account | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Sync/accounts | Cross-device sync | ✗ | ? | ~ (Plus) | ✗ | ✗ | ? | ✗ | ✓ (Google acct) | ✗ | ~ (account key) | ✗ | ✗ | ~ (sign-in, AI votes only) | ✗ | ✗ | ✗ | ✗ |
| Sync/accounts | Mobile companion app | ✗ (Android planned) | ~ (Firefox Android) | ~ (Safari iOS) | ✗ | ~ (Firefox Android) | ✓ (BlockScroll upsell) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (iOS/Android) | ✗ | ✗ | ✗ | ✗ |
| Anti-bypass | Password / PIN / settings lock | ✗ | ✗ | ✓ | ✗ | ✓ | ? | ✗ | ? | ✓ | ✓ (PIN) | ? | ✓ (60 s hold) | ✓ (challenge) | ✗ | ✗ | ✗ | ✗ |
| Anti-bypass | Escalating strikes → lockout | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-bypass | Session cannot be ended early | ✓ (Full level) | ✗ | ? | ✗ | ✗ | ~ | ✗ | ? | ✗ | ✓ (PIN) | ✓ (strict) | ✗ | ~ | ✓ | ✗ | ✗ | ✗ |
| Anti-bypass | Uninstall / extensions-page protection | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Privacy | Declares no data collected | ✓ | ✓ | ~ (AI summaries) | ~ (mailgun host) | ✓ | ✗ (comms, activity) | ✓ | ✓ | ? | ✓ | ✓ | ~ (declares "user activity") | ~ (optional sign-in) | ✓ | ✓ | ✓ | ✓ |
| Privacy | Narrow permissions (no `<all_urls>`/`tabs`) | ✓ | ✓ | ~ (`management`, `scripting`) | ~ (`tabs`) | ✓ | ? | ✓ | ✓ | ~ (`management`) | ✗ (`tabs`, `idle`, 11 hosts) | ✓ | ? | ✗ (`<all_urls>`, `identity`) | ? | ? | ✓ | n/a |
| Privacy | Open source | ✓ (MIT) | ✗ | ✗ | ✓ (MPL) | ✓ (GPL) | ✗ | ✓ (MIT) | ✗ | ✗ | ✓ (MIT) | ✓ (MIT) | ✗ | ✗ | ? | ✗ | ✓ (MIT) | ✓ |
| Privacy | No network by design, tested | ✓ | ? | ✗ | ✗ | ? | ✗ | ? | ✗ (sync) | ? | ✗ (sync opt.) | ~ (claims) | ~ (claims) | ✗ | ~ (claims) | ~ (claims) | ? | ✓ |
| Platforms | YouTube Shorts | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ |
| Platforms | Instagram Reels | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ |
| Platforms | TikTok | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (host perm) | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | ✗ | ✗ |
| Platforms | Facebook Reels | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (feed) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ |
| Platforms | Chrome / Edge / Firefox | ✓ ✓ ✓ (sideload) | ✓ ✓ ✓ | ✓ ✓ ✓ (+Safari) | ✓ ✗ ✓ (both stale) | ✓ ? ✓ | ✓ ? ✗ | ✓ ? ✓ | ✓ ? ✓ | ✓ ? ✓ | ? ? ✓ | ✓? ? ✓ | ✓ ? ✗ | ? ? ✓ | ✓ ✗ ✗ | ✓ ✗ ✗ | ✓ ? ✓ | ~ (uBO MV2 gone on Chrome) |
| Pricing | Core free | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Pricing | Paid tier | ✗ | ✗ | ✓ (Plus, subscription) | ✗ | ✗ | ✓ (IAP) | ✗ | ✓ (IAP) | ✗ (donations) | ✗ | ✗ | ✗ | ✗ (desktop) | ✗ | ✓ (€2.99 once) | ✗ | ✗ |

### 1B. General blockers, mindful-pause tools and time trackers

Columns: **RL** Reelity · **LB** LeechBlock NG · **BS** BlockSite · **SFd** StayFocusd · **SFr** StayFree · **FR** Freedom · **OS** one sec · **OP** Opal · **CS** Clearspace · **IN** Intentional (Jamzi) · **MB** Mindful Browsing · **RT** RescueTime · **RZ** Rize · **WT** Webtime Tracker

| Group | Feature | RL | LB | BS | SFd | SFr | FR | OS | OP | CS | IN | MB | RT | RZ | WT |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Tracking | Counts individual reels/Shorts | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Tracking | Time on short video specifically | ✓ | ✗ | ✗ | ✗ | ~ (per site) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (per site) | ~ (per URL) | ~ (per site) |
| Tracking | Live on-page counter / overlay | ✓ | ~ (countdown in tab title) | ✗ | ~ (timer badge) | ~ (badge) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Tracking | Per-platform breakdown | ✓ | ~ (per block set) | ✓ | ✓ | ✓ | ✗ | ? | ? | ? | ✗ | ✗ | ✓ | ✓ | ✓ |
| Tracking | Time on all websites | ✗ | ~ | ✓ | ✓ | ✓ | ✗ | ~ | ? | ? | ✗ | ✗ | ✓ | ✓ | ✓ |
| Hiding | Hides Shorts/Reels entry points in feeds | ✗ | ✗ | ✗ | ✓ (YouTube) | ✓ (in-app blocking, 6 apps) | ✗ | ✗ | ✗ | ✗ | ~ (Pro "Deep Clean" YT) | ✗ | ✗ | ✗ | ✗ |
| Hiding | Stops reel pages | ✓ | ✓ (URL patterns) | ✓ (URL) | ✓ | ✓ | ~ (whole site) | ~ (pause) | ~ (site) | ~ (site) | ~ (site) | ✗ | ~ (premium, site) | ✗ | ✗ |
| Hiding | Opens Shorts as normal videos | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Hiding | Blocks arbitrary websites | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ~ | ✗ |
| Friction | Wait / countdown | ✓ | ✓ (delaying) | ✗ | ✗ | ✗ | ✗ | ✓ | ? | ? | ✓ (10 min Focus Lock) | ✗ | ✗ | ✗ | ✗ |
| Friction | Typed text challenge | ✓ | ✓ (random access code) | ✗ | ✓ (settings) | ✓ (text challenge) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Breathing / mindful pause | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ? | ✗ | ~ (photo + question) | ✗ | ✗ | ✗ |
| Friction | Intention prompt / "rather do" list | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (follow-up questions in app; ext ~) | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Friction | Effort to earn time (pushups, puzzle) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ~ (pushups, mobile) | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Timed window after override | ✓ | ✓ | ✗ | ✗ | ~ | ✗ | ✓ (re-intervention) | ? | ? | ? | ✓ (10 min reminder) | ✗ | ✗ | ✗ |
| Scheduling | Schedules | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (premium) | ✗ (requested) | ✓ | ? | ✓ | ✗ | ✓ | ✗ | ✗ |
| Scheduling | Focus timer / lockdown | ✓ | ✓ (lockdown) | ✓ (pomodoro) | ✓ (nuclear) | ✓ | ✓ | ✗ | ✓ | ? | ✓ | ✗ | ✓ (premium) | ✓ | ✗ |
| Limits | Daily time limit | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ? | ✓ | ✗ | ✗ | ✗ | ✗ | ~ (one variant) |
| Limits | Daily count limit | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Limits | Periodic reminder | ✓ | ✗ | ✗ | ✗ | ✓ (over-use) | ✗ | ✓ (re-intervention) | ✗ | ✗ | ✗ | ✓ | ✓ (alerts) | ✓ (break alerts) | ✗ |
| Limits | Hard limit | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (Locked Mode) | ✗ | ~ | ? | ~ | ✗ | ✗ | ✗ | ✗ |
| Insights | History dashboard | ✓ | ~ (stats table) | ✓ (insights) | ✓ | ✓ | ✗ | ~ | ~ | ? | ✗ | ✗ | ✓ | ✓ | ✓ |
| Insights | Hour-of-day / pattern | ✓ | ✗ | ? | ? | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ~ |
| Insights | Plain-language observations / weekly comparison | ✓ | ✗ | ? | ✗ | ~ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (weekly report) | ✓ (AI summaries) | ✗ |
| Insights | Data export | ✓ | ✓ (settings) | ✗ | ✗ | ✓ (backup) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✓ (CSV) |
| Customisation | Custom block page / message | ~ (fixed calm page) | ✓ | ✓ | ✓ | ✓ | ~ (green screen) | ✓ | ? | ? | ✗ (affiliate ads) | ✓ (photos) | ✗ | ✗ | ✗ |
| Customisation | Greyscale | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Sync/accounts | No account needed | ✓ | ✓ | ~ (premium needs one) | ✓ (optional Google sign-in) | ~ | ✗ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ |
| Sync/accounts | Cross-device sync | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ~ | ~ (iPhone → desktop, one way) | ✗ (separate sub) | ✗ | ✗ | ✓ | ✓ | ✗ |
| Sync/accounts | Mobile app | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ |
| Anti-bypass | Password / PIN | ✗ | ✓ | ✓ | ✓ (typing) | ✓ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-bypass | Strikes → lockout | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-bypass | Locked session | ✓ | ✓ | ~ | ✓ (nuclear) | ~ | ✓ (premium) | ✗ | ~ | ? | ~ | ✗ | ~ | ✗ | ✗ |
| Anti-bypass | Uninstall / extensions-page protection | ✗ | ~ (can block extensions page) | ✓ | ✗ | ? | ~ (desktop app) | ✗ | ✗ (reviews: can toggle off) | ? | ✗ | ✗ | ✗ | ✗ | ✗ |
| Privacy | Declares no data collected | ✓ | ✓ | ✗ (web history) | ✗ (opt-out sharing, AI training per policy) | ✗ (PII, location, web history…) | ✗ (auth info) | ✓ | ? | ✗ (PII, web history) | ~ (limited analytics, affiliate) | ✓ | ✗ (cloud) | ✗ (cloud) | ✓ (claims) |
| Privacy | Narrow permissions | ✓ | ✗ (`<all_urls>`, `tabs`) | ✗ (`<all_urls>`, cookies, webRequest) | ✗ (all sites) | ✗ | ? | ✗ (`<all_urls>`) | ? | ? | ✓ (tabs + YouTube) | ? | ✗ | ✗ | ✗ |
| Privacy | Open source | ✓ | ✓ (MPL) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (MIT) | ✓ | ✗ | ✗ | ? |
| Platforms | YT / IG / TikTok / FB coverage | ✓✓✓✓ | any URL | any URL | any URL | any + in-app | site level | site level | site level | site level | site level | site level | site level | site level | site level |
| Platforms | Chrome / Edge / Firefox | ✓ ✓ ✓ | ✓ ✓ ✓ | ✓ ✓ ✓ | ✓ ✓ ✗ | ✓ ✓ ✓ | ✓ ✓ ✓ | ✓ ✓ ✓ | ✓ ? ✗ | ✓ ? ✗ | ✗ ✗ ✓ | ✓ ? ? | ✓ ? ✓ | ✓ ✓ ✓ | ✓ ? ? |
| Pricing | Core free | ✓ | ✓ | ~ (6 sites) | ✓ | ✓ | ~ (start-now only) | ✓ | ~ | ✗ | ~ (10 sites) | ✓ | ~ (Lite) | ✗ (trial) | ✓ |
| Pricing | Paid tier | ✗ | ✗ | ✓ | ✗ | ✗ | ✓ ($8.99/mo, $39.99/yr, lifetime) | ✓ (IAP) | ✓ | ✓ | ✓ ($29.99 lifetime or $4.99/mo, conflicting) | ✗ | ✓ (~$6.50–9/mo) | ✓ | ✗ |

---

## 2. Per-product notes

### Reel- and YouTube-focused

**Unhook – Remove YouTube Recommended & Shorts** (unhook.app)
- Chrome 1,000,000 users, 4.9 (4.7K), v1.6.9, updated 22 Mar 2026, "Featured". Firefox 172K daily users, 4.63 (1,211). Edge listing exists. Free, closed source ("All Rights Reserved").
- Approach: CSS/DOM hiding with ~25 toggles: home feed, sidebar, end screens, comments, Shorts, Explore/Trending, live chat, mixes, autoplay; "hide and redirect subscriptions" (home → Subscriptions).
- Privacy: declares no data; Firefox permissions are `storage`, `webRequest` and YouTube hosts only.
- Praise: "life changing", calmer YouTube, no rabbit holes. Complaints (Oct–Nov 2026): video playback breaks (crashes, unclickable, fullscreen/caption issues); earlier complaints about long gaps between updates and closed source. An open-source GPL fork, **Unhook NG** (Firefox, 271 users, v1.4, May 2026), exists because of that.
- No counting, limits or friction at all. It is the category leader on users and ratings while doing only one thing.

**UnTrap for YouTube** (untrap.app)
- Firefox 23K daily users, 3.42 (228), v12.4, Oct 2026. Chrome, Edge, Safari (incl. iOS) also. Closed source.
- Claims "200+ YouTube controls": hide Shorts/comments/related, grey or blur thumbnails, keyword/channel/regex filters, password-protected settings, focus mode, scheduled focus sessions, **opening delays**, hotkeys, AI video summaries and transcripts.
- Pricing: free core, **UnTrap Plus** subscription (unlimited AI summaries, cloud sync). Permissions include `management` and `scripting`.
- Complaints: a wave of 1-star reviews in Oct–Nov 2026 (~70% of the latest 40) about features moving behind a **subscription paywall**; users say they would pay once, not monthly. Others object to AI features and data going to models. Clear lesson: users punish paywalling features they already had.

**DF Tube (Distraction Free for YouTube)**
- Chrome original ~300–400K users, 4.6 (1.1K) *(snippet)*; reported as flagged by Chrome for not following MV3 best practice; replacements "DF Tube New" (~10–20K) and "DF UTube" (~2K) exist. Firefox version 9.8K users, 4.56 (266), **last updated Nov 2019**, MPL licence.
- Hides sidebar, end-screen related videos, home grid, comments, playlists; disables autoplay. Pre-dates Shorts.
- Firefox permissions include `api.mailgun.net` (probably a feedback form), `tabs`, notifications. Abandoned-but-popular is a recurring pattern.

**BlockTube** (amitbl, GPL-3.0, GitHub)
- Firefox 35K users, 3.87 (538), v0.4.8 Feb 2026. Chrome listing too.
- Filters videos/channels/comments by keyword, regex, channel ID, runtime; blocks Shorts, Movies, Explore; hides watched videos; options password; advanced filtering via a user-written JavaScript function; filtering runs before render.
- Permissions: `storage`, `unlimitedStorage`, YouTube hosts only. Complaint: some users say Shorts slip through; rating dragged by breakage after YouTube changes.

**Remove YouTube Shorts** (CWS id mgngbgbhliflggkamjnpdmegbkidiapm)
- Chrome 300,000 users, 4.7 (725), v2.1.9 updated 29 Nov 2026, in-app purchases.
- Removes Shorts from search, feed, recommendations; has grown into a bundle: Focus Lock, Habit Tracking, Ad Block, Themes & Moods, PiP, volume boost, custom seek bar. Upsells **BlockScroll** mobile app.
- Privacy: declares handling "Personal communications" and "User activity". A simple Shorts hider that now collects data is a weak spot we can attack.

**ShortsBlocker family** (many near-identical listings)
- "ShortsBlocker – Remove Shorts from YouTube" (SageMod, v1.5.0, Aug 2023): removes Shorts from home, tabs, search, subscriptions. "Shorts Blocker" (ckagfh…): reviewers note the sidebar Shorts button still shows. "Block YouTube Shorts — Shorts Blocker" (shortsblocker.app, swifterapps): three modes *(listing text via snippet)*: block completely, **disable scrolling on the Shorts page**, or **open Shorts in the regular player**.
- Typically free, tiny, single-purpose, unmaintained; the store is crowded with clones of 2–50K users each. Ratings are high but thin.

**uBlock Origin cosmetic filter lists**
- Community lists such as `gijsdev/ublock-hide-yt-shorts` (original, v1.8.0 Jan 2023) and the maintained fork `i5heu/ublock-hide-yt-shorts`, plus lists that also hide Playables. Gigazine walkthrough Feb 2026.
- Pure hiding, zero friction or stats, fully transparent. Limitation: full uBlock Origin (MV2) no longer runs on Chrome; uBO Lite does not take these lists the same way. Firefox users keep this option.

**News Feed Eradicator** (Jordan West, MIT)
- Chrome ~200K, 4.5 (2.4K), v3.0.6 Nov 2026. Firefox 9.2K, 4.64 (192). Free.
- Replaces feeds (Facebook, X, LinkedIn, Reddit, Substack, others) with a quote; customisable regions; **snooze** for a short time. Permissions `storage` + `scripting`, sites granted on request: a good least-privilege pattern.
- 2024 reviews complained it broke on X/YouTube; v3 rewrite in 2026 revived it. Not Shorts/Reels-specific.

**UnDistracted** (undistracted.app)
- Chrome ~70K, 4.8 (635), v3.7.10 Nov 2026, in-app purchases. Firefox 895, 4.0 (8), last update Mar 2025.
- Hides sections or fully blocks Facebook, Instagram, YouTube, X, LinkedIn, Reddit, Netflix; settings sync via Google account. Declares no data collected. Details of timers or passwords are not visible in the listing *(unverified)*.

**SocialFocus: Hide Distractions**
- Firefox 15.8K, 4.30 (141), v8.0 Aug 2026; Chrome 4.6 (176) *(snippet)*. Free with donations; closed source.
- Very broad element hiding across YouTube (incl. Shorts), Facebook (incl. Reels), Instagram, LinkedIn, Reddit, X, Gmail ads, Twitch, Bluesky; password protection; settings export/import. Permissions include `management`.

**ScrollBlock** (Aditya Kolekar, MIT, 2026 newcomer)
- Firefox 127 users, 5.0 (2), v1.2.1 Jun 2026.
- Hides Shorts/Reels/FB Reels, **redirects Shorts links to the regular player**, nudges after **8 full screens of scrolling or 8 consecutive short videos** with time on the site and total social time today, PIN-locked sites, daily minute quotas (blocked until tomorrow), optional cross-device sync with an account key, 9 platforms.
- Permissions are broad (`tabs`, `idle`, 11 hosts). The "scroll-distance nudge" is a nice idea for feeds that are not reels.

**FocusTube – Shorts, Reels & Feed Blocker** (Malek Wael, MIT)
- Firefox 438 users, 4.86 (7), v2.5.3 Nov 2026. A Chrome "FocusTube: Distraction Blocker" exists *(maybe the same developer, unverified)*.
- YouTube, Instagram, TikTok, Facebook, LinkedIn, Reddit; **three strictness levels: immediate block, warn before opening, passive hide**; focus/break timer; local blocked-count stats; no telemetry. Permissions: `storage`, `alarms`, `notifications`, 5 hosts. The closest conceptual match to Reelity's levels.

**WallHabit** (Michele Lattante, 2026)
- Chrome 510 users, no ratings, v0.1.1 May 2026. Free, no account.
- Instagram: hide Reels, Explore, Stories, search, plus a **"DMs only" mode**. YouTube: hide Shorts, redirect Shorts URLs, hide comments. Facebook focus mode. Any site: **hold-to-unlock** (hold a button 10–300 s) giving 5 min–8 h access. Settings change needs a 60 s hold.
- Privacy section declares "User activity" despite "we do not track" text. Mismatches like this are common.

**RelockIn** (2026)
- Firefox 24 users, v2.2.0 Nov 2026, closed source, `<all_urls>` + `identity`.
- Unique: **community-voted list of AI-generated YouTube channels** to label/cover/hide "AI slop". Also hides Shorts/Reels/feeds (40+ options), timed sessions, daily limits, schedules, binge breaks, usage stats, challenge before deleting a rule or overriding a schedule. Free on desktop; iOS/Android apps.

**ReelCounter** (2026, the most direct look-alike of Reelity)
- Chrome 110 users, 5.0 (4), v1.0 May 2026. Free, local.
- Counts YouTube Shorts and Instagram Reels in a **floating widget that turns blue → yellow → red** as you approach a limit; session time; Focus Mode (full-screen warning + redirect home); daily video limit with **non-dismissable overlay**; break reminder every N videos; daily/weekly/monthly counts and 7-day chart. No TikTok or Facebook, no friction beyond the wall.

**Other 2025–2026 counters and "tax" ideas** (all tiny, 4–20 users)
- **Brainrot Tax** (€2.99 one-time Pro): combined count over Shorts, Reels and TikTok; after every 10 videos a **trivia quiz** must be answered to continue; streaks and 7-day history; Pro adds custom limit, quiz length, focus hours, 1 daily snooze.
- **TickTock**: caps at 5 or 10 reels per 30 minutes across Shorts, Reels, TikTok, Snapchat, Twitch; popup shows count and time to reset.
- **Brainrot Tracker**: floating timer + session counter on Shorts, Reels, FB Reels, X; resets on browser close.
- **YouTube Shorts Manager**: per-session Shorts count and time, alert at 75% (yellow) and over limit (red), default 100 Shorts / 60 min.
- **Shorts View Time** (2023): per-window counter, resets on refresh.
- **ReelStop**: blocks after 15 videos/day *(snippet)*. **Countmyreels**: counts reels, reminds after N minutes *(snippet)*.
- **BlockTok**: watch-time allowance in a rolling window, focus hours, **unlock puzzles** (sliding tiles, word unscramble), "Saved Tabs" to park links for later; permissions `tabs`, `storage`, `alarms`.
- **Watchtime Tracker** (YouTube/Twitch watch time) added a separate Shorts tab in v3.0 (Jul 2026) *(developer post, not verified)*.

**Instagram / Facebook specific**
- **Antigram – Explore & Reels Blocker** (MIT): Firefox 1.4K, v2.1.1 May 2025. Blocks Reels, Explore, Stories, feed, suggested follows, Threads links, and **redirects to the "Following" feed**. Only `storage` + instagram.com.
- **Untrap Insta (open source)**: hides Reels and Explore; 34 users. **Instagram Focus** (Firefox): hides Reels/feed/Stories/like counts, time limits. **Reels Off** (Firefox): hides Reels link and redirects `/reels/` to home.
- **Kill News Feed** (Neal Wu, the original FB feed killer): Chrome ~2K, 2.7 (30) *(snippet)*; effectively superseded by News Feed Eradicator.

**TikTok specific**
- "Block TikTok"-style listings just close or redirect the tab. **TCon – TikTok Time Controller** (1 rating) limits TikTok time. Nothing in this space has scale; TikTok on desktop is mostly covered by multi-platform tools (FocusTube, ScrollBlock, RelockIn, StayFree in-app blocking).

### General blockers and wellbeing tools

**LeechBlock NG** (James Anderson, MPL-2.0)
- Chrome 100K, **5.0 (1.7K)**, v1.8 Oct 2026. Firefox 114.5K, 4.83 (2,073). Free, open source, no ads.
- Up to 30 block sets; schedules, time limits per period (e.g. 10 min/hour), **lockdown**, **delaying page** (countdown instead of block), password or **random access code** to open options, keyword blocking, wildcards, exceptions, statistics.
- Permissions are broad (`<all_urls>`, `tabs`, `webNavigation`), but it declares no data collection. Praise: "my YouTube addiction is cured", override friction works. Complaint: setup is confusing at first.

**BlockSite** (BlockSite LP)
- Chrome 1,000,000, 4.5 (32.5K), v8.1.1 Nov 2026. Firefox 32.6K, 3.71 (1,269), last updated Apr 2024.
- Blocklist, schedules, password, per-site daily limits, insights, Pomodoro focus, adult filter, custom block page, redirects, **uninstall prevention**, mobile-app sync. Freemium with a 3-day trial; reviews say the free tier allows only ~6 sites.
- Privacy: CWS declares "web history"; the Firefox description lists visited URLs, IP, OS, browser and timestamps (for the adult filter); permissions include cookies and webRequest. A Feb 2026 research list of 287 extensions alleged to leak browsing history was reported to include "BlockSite block Websites" *(Hackread snippet; The Register article does not name it; unverified)*. Complaints: paywall, constant upsell, opt-in popups, over-blocking.

**StayFocusd** (now Sensor Tower)
- Chrome ~700K, 4.4–4.5 (8.6K); recent reviews average ~3.4 per Tooltivity. Free.
- Per-site daily time limits, **Nuclear Option** (block all but an allowlist for N hours, ~23 h cap per a reviewer), schedules, **typing challenge before changing settings**, YouTube Shorts/comments/recommendations blocking, analytics, sync with Android.
- Privacy: Tooltivity reports data sharing **on by default** (page views, query parameters, ad data) and rates it "High risk"; the Sensor Tower policy allows anonymised use for AI training and selling derived products. Complaints: stops working or loses state, updates wipe block lists, privacy.

**StayFree – Website Blocker, Web Usage Stats, Shorts Blocker** (Sensor Tower)
- Chrome ~200K, 4.4 (2.8K), v2.11.7 Nov 2026; Firefox ~4–5K. Free.
- Usage charts, cross-device sync (Android, desktop, browsers), limits by schedule/daily/category, **in-app blocking on YouTube, TikTok, Instagram, Facebook, X, Snapchat**, keyword blocking, over-use reminders, PIN or text challenge, new-tab page, an "ads you see" profile.
- Declares handling PII, personal communications, location, web history, user activity, website content. Complaints: limits don't sync between app and extension, laggy new tab, inaccurate tracking.

**Freedom** (Eighty Percent Solutions)
- Chrome 50K, **3.2 (103)**, v19.1.0 Jul 2026. Chrome, Firefox, Edge, Opera.
- On Mac/Windows it is only a bridge to the desktop app; standalone only on ChromeOS/Linux. Calm green block screen. Account required.
- Premium $8.99/month or $39.99/year; lifetime "Forever" ($99.50–$199, sources conflict); scheduling, recurring sessions and **Locked Mode** are premium. Not reel-aware.

**one sec**
- Chrome ~30K, **4.9 (1.2K)**, v1.4.2 Sep 2026. Firefox 2.4K, 4.82 (158). Safari/Edge too; iOS/Android/Mac apps. Free with in-app purchases.
- Full-screen **pause with a deep breath** before opening chosen sites, re-intervention, blocking, doom-scrolling protection; data stored offline on device, no accounts; cites a Max Planck study (57% less social media use, *developer claim*).
- Permissions `<all_urls>`, `tabs`. Complaints: overlays stack or re-trigger on YouTube navigation, waits twice after leaving a tab, paid features, **no scheduling**.

**Opal: Focus & Save Time**
- Chrome rating ~4.0–4.1 (~30 ratings) *(snippet)*; earlier listing marked "[OUTDATED]". Account-based; paid Opal Pro on mobile.
- Blocks sites on schedules; starting a focus session on iPhone blocks sites on desktop (one-way sync). Complaints: you can just switch the extension off (`chrome://extensions` cannot be blocked), schedules failing, "pretty basic".

**Clearspace**
- Chrome 1K, 4.7 (65), v0.4.6, **last updated Nov 2024**. In-app purchases; separate subscription from the phone app.
- Website limits and blockers. Declares PII and web history. The phone app's signature idea, **earning minutes with push-ups**, does not appear in the extension. Users complained TikTok/Instagram could not be added.

**ScreenZen (web)**
- No real browser product. Firefox "ScreenZen Blocker" is only a companion to the macOS app. A Chrome listing "ScreenZen – Mindful Browsing" has ~37 users and 3.0 (2) and may not be official *(unverified)*. Its listing text: countdown delays, mindful prompts, usage limits.

**Intentional – Block Distracting Websites** (Jamzi, MIT)
- Firefox 86 users, no ratings, v1.1.21 May 2026. One-click blocking, **Focus Lock (10-minute delay before a bypass)**, focus schedules, "Deep Clean" for YouTube (Pro).
- Free: 10 sites + 1 schedule; Pro $29.99 lifetime (another listing says $4.99/month). Says it may collect "limited product analytics" and **may show affiliate recommendations on blocked pages**.
- Related "intention" tools: **Intention** (open source, an LLM asks what you are up to and grants timed access for a good reason), **Intentionality** (state your reason and rate your focus), **Intent Lock** (on-device AI blocks pages unrelated to your current goal).

**Mindful Browsing** (inkandfeet, open source)
- Chrome ~4K, 4.4 (52), v2.0.1 Apr 2026 (rewrite). Free, no tracking.
- Does not block: asks "do you want to visit?", shows a landscape photo and your own list of **things you'd rather do**, and reminds you after 10 minutes if you continue.

**Time trackers (RescueTime, Rize, Timing, Webtime Tracker)**
- **RescueTime**: desktop-first; browser extensions feed URLs to a cloud account; Focus Sessions (block sites across all devices) are premium (~$6.50–$9/month, sources conflict). Weekly reports.
- **Rize**: desktop app; Chrome/Firefox extensions only exist to pass URLs for categorisation; paid subscription, account.
- **Timing** (macOS): no extension at all; reads browser URL and title at OS level, excludes private windows.
- **Webtime Tracker** (CWS ppaojnbm…): per-site time, total and daily averages, counts only when the window is active, idle setting, backup and CSV export, local. Several clones share the name.
- None of them understand "a reel"; they measure domains.

---

## 3. Patterns that win

1. **Do one thing and stay out of the way.** The two biggest YouTube tools (Unhook 1M, Remove YouTube Shorts 300K) are toggle lists that hide UI. Install → instantly calmer page, nothing to configure, nothing to fight.
2. **Hide the doorway, not just the room.** Almost every reel tool removes Shorts shelves, Reels tabs and Explore so the temptation never appears. Blocking only the reel page (Reelity today) still leaves thumbnails in every feed.
3. **Redirect instead of block.** Shorts → normal player (ScrollBlock, ShortsBlocker.app, many Firefox redirectors), home → Subscriptions (Unhook), Instagram → Following feed (Antigram), Facebook → "DMs only" (WallHabit). Users keep what they came for and lose the infinite scroll.
4. **Friction beats walls.** The highest-rated blockers add a delay or effort instead of a hard wall: one sec (breath, 4.9), LeechBlock delaying page and access codes (5.0), StayFocusd typing challenge, WallHabit hold-to-unlock, Intentional 10-minute lock, Brainrot Tax quiz, BlockTok puzzles.
5. **Graduated strictness.** FocusTube (block / warn / hide), Reelity (three levels), RelockIn (challenge to delete a rule). People choose their own pain.
6. **Free, open source, no account earns trust and five stars.** LeechBlock (5.0, MPL), News Feed Eradicator (MIT), one sec (no accounts). Reviews explicitly mention "no ads" and "open source".
7. **Count-based limits are rising.** 2026 newcomers (ReelCounter, TickTock, Brainrot Tax, ReelStop, YouTube Shorts Manager) limit by *number of videos*, not minutes, with colour-changing counters. Nobody has scale yet: the space is open.
8. **Multi-platform in one tool.** New entrants cover YouTube + Instagram + TikTok + Facebook (+ LinkedIn, Reddit, X). Single-site tools are being squeezed.
9. **Least-privilege permissions.** NFE requests site access per site; Antigram, BlockTube and Unhook ask only for their hosts. Reviewers notice.
10. **Snooze / break windows.** NFE snooze, WallHabit 5 min–8 h unlock, Mindful Browsing 10-minute reminder, Reelity 5-minute break. Allowing a bounded exception reduces uninstalls.

## 4. Common complaints

1. **Breaks when the site changes.** The #1 complaint for every DOM-hiding tool (Unhook playback bugs Oct–Nov 2026, NFE on X in 2024, DF Tube abandoned since 2019, ShortsBlocker clones that miss the sidebar button).
2. **Paywalls and subscriptions for basic features.** UnTrap's Oct 2026 backlash; BlockSite's 6-site free tier; Freedom locking schedules and Locked Mode; one sec "lots of paid stuff". Users accept a one-time price far more than a subscription.
3. **Data collection by "productivity" tools.** Sensor Tower's StayFocusd/StayFree (sharing on by default, AI training clause, PII/location declared), BlockSite (web history, IP), Remove YouTube Shorts (communications, activity), Clearspace (PII). Mismatches between "we don't track" text and the store's data section (WallHabit).
4. **Too easy to bypass.** Opal (turn the extension off), BlockSite premium lock "disabled in two clicks", Freedom's extension useless without the desktop app. No extension can stop the user from opening `chrome://extensions`.
5. **Overlays that stack, re-trigger or nag.** one sec breathing screens stacking on YouTube URL changes and re-triggering after a tab switch.
6. **Losing settings.** StayFocusd updates wiping block lists; Mindful Browsing entries deleted (old versions).
7. **Confusing setup.** LeechBlock's block sets and options pages.
8. **AI features nobody asked for.** UnTrap reviewers objecting to AI summaries and data going to models; StayFocusd AI usage counter.
9. **Separate products per device.** Clearspace extension a separate subscription from the app; StayFree limits not syncing between app and extension; Opal sync only one way.
10. **Thin or abandoned listings.** Many reel blockers are weekend projects with <100 users and no updates.

## 5. Uncertainties and gaps

- CWS pages for DF Tube, ShortsBlocker.app, UnTrap, SocialFocus (Chrome), ScreenZen, Opal and ReelStop could not be loaded by the fetcher; their numbers are from search snippets.
- Freedom and Intentional pricing differ between sources. RescueTime pricing differs between review sites.
- The BlockSite mention in the Feb 2026 "287 extensions" report comes from one secondary article; the primary report was not checked.
- "Minimal" as a single named product could not be identified; results were "Minimal YouTube", "Minimal Twitter/X", "minimal web", "Social Minimal" and the Typefully "Minimal Theme for Twitter/X".
- "Distraction-free Instagram" and "Insta Blocker" did not resolve to one leading product; Antigram, Untrap Insta, Instagram Focus and Reels Off cover that job.
- Edge Add-ons listings were not checked individually; most Chrome extensions also install on Edge from the CWS.

## 6. Sources

Chrome Web Store
- Unhook: https://chromewebstore.google.com/detail/unhook-remove-youtube-rec/khncfooichmfjbepaaaebmommgaepoid
- ReelCounter: https://chromewebstore.google.com/detail/fcmmaciobifjnbkdbhleadikhdhgkkkc
- Shorts View Time: https://chromewebstore.google.com/detail/shorts-view-time/hgbhnhhbnghkdgpojkalgmkjmbmfmmmd
- YouTube Shorts Manager: https://chromewebstore.google.com/detail/donjdppdlbdcjiplieickpikefeackej
- Remove YouTube Shorts: https://chromewebstore.google.com/detail/remove-youtube-shorts/mgngbgbhliflggkamjnpdmegbkidiapm
- ShortsBlocker (SageMod): https://chrome.google.com/webstore/detail/shortsblocker-remove-shor/oahiolknhkbpcolgnpljehalnhblolkm
- Shorts Blocker: https://chromewebstore.google.com/detail/shorts-blocker/ckagfhpboagdopichicnebandlofghbc
- Block YouTube Shorts — Shorts Blocker: https://chromewebstore.google.com/detail/hineadfehgklomeomhnofpihfpoahkpf and https://shortsblocker.app/
- DF Tube: https://chromewebstore.google.com/detail/df-tube-distraction-free/mjdepdfccjgcndkmemponafgioodelna ; DF Tube New: https://chromewebstore.google.com/detail/df-tube-new-distraction-f/kchgllkpfcggmdaoopkhlkbcokngahlg
- BlockTube: https://chrome.google.com/webstore/detail/blocktube/bbeaicapbccfllodepmimpkgecanonai
- News Feed Eradicator: https://chromewebstore.google.com/detail/news-feed-eradicator/fjcldmjmjhkklehbacihaiopjklihlgg
- UnDistracted: https://chromewebstore.google.com/detail/undistracted-hide-faceboo/pjjgklgkfeoeiebjogplpnibpfnffkng
- SocialFocus: https://chromewebstore.google.com/detail/socialfocus-hide-distract/abocjojdmemdpiffeadpdnicnlhcndcg
- UnTrap: https://chromewebstore.google.com/detail/untrap-hide-feedsyoutube/nllagiekgpllgkofbkekfhlgipjnmpbi and https://untrap.app/
- WallHabit: https://chromewebstore.google.com/detail/wallhabit-hide-instagram/bekakclnikebgdlldpedgmcbklanhfjo
- ClutterBlock: https://chromewebstore.google.com/detail/clutterblock/bkobkilehjapcgjeljmeagigflemjaii
- BlockTok: https://chromewebstore.google.com/detail/gkmlnkcofnhniibnpcbloaefhcpifcnp
- Brainrot Tax: https://chromewebstore.google.com/detail/brainrot-tax/hbghablepihaihgpcmhbnekofdbajabk
- Brainrot Tracker: https://chromewebstore.google.com/detail/brainrot-tracker/jimhbfimfbbegmehoeijdegoagefnblm
- TickTock: https://chromewebstore.google.com/detail/iamoaaflepndblhlhkojlhkaecgccmpe
- ReelStop: https://chromewebstore.google.com/detail/reelstop/aokggihdcgmpdkfkongbfobdnckjigap
- TCon: https://chromewebstore.google.com/detail/tcon-%E2%80%93-tiktok-time-contro/bckcieindnmgdadmcohkpebpkoabdiab
- Kill News Feed: https://chrome.google.com/webstore/detail/kill-news-feed-stories/ggjocnbfiiifcaghdkkpgcpdednmnocb
- LeechBlock NG: https://chromewebstore.google.com/detail/leechblock-ng/blaaajhemilngeeffpbfkdjjoefldkok
- BlockSite: https://chromewebstore.google.com/detail/blocksite-block-websites/eiimnmioipafcokbfikbljfdeojpcgbh
- StayFocusd: https://chromewebstore.google.com/detail/stayfocusd-block-distract/laankejkbhbdhmipfmgcngdelahlfoji
- StayFree: https://chromewebstore.google.com/detail/stayfree-website-blocker/elfaihghhjjoknimpccccmkioofjjfkf
- Freedom: https://chromewebstore.google.com/detail/freedom-website-blocker/abdkjmofmjelgafcdffaimhgdgpagmop
- one sec: https://chromewebstore.google.com/detail/femnahohginddofgekknfmaklcbpinkn
- Opal: https://chromewebstore.google.com/detail/opal-focus-save-time/lmhpbdikmpeolddmaemjgbhbpngeeopj
- Clearspace: https://chromewebstore.google.com/detail/clearspace/geebjpiagpchjgjdanomkgjhcjnahjfe
- ScreenZen – Mindful Browsing: https://chromewebstore.google.com/detail/screenzen-–-mindful-brows/dabhdmjpmominmgcganijolcalgnafjf
- Mindful Browsing: https://chromewebstore.google.com/detail/mindful-browsing/cciemibfcmeeiijeefebhojenhnpoibc
- Webtime Tracker: https://chrome.google.com/webstore/detail/webtime-tracker/ppaojnbmmaigjmlpjaldnkgnklhicppk
- Rize: https://chromewebstore.google.com/detail/rize/ecdaljaihggkpfkmolbmlclblobfiicn
- Intentionality: https://chromewebstore.google.com/detail/intentionality/bgmlmjomgakcgkgngpeimmkofpicpbfn

Firefox Add-ons (listing and `api/v5` JSON)
- https://addons.mozilla.org/firefox/addon/youtube-recommended-videos/ (Unhook) and reviews feed https://addons.mozilla.org/api/v5/ratings/rating/?addon=youtube-recommended-videos
- https://addons.mozilla.org/firefox/addon/unhook-ng/
- https://addons.mozilla.org/firefox/addon/untrap-for-youtube/ and reviews feed https://addons.mozilla.org/api/v5/ratings/rating/?addon=untrap-for-youtube
- https://addons.mozilla.org/addon/df-youtube/
- https://addons.mozilla.org/firefox/addon/blocktube/
- https://addons.mozilla.org/firefox/addon/news-feed-eradicator/
- https://addons.mozilla.org/firefox/addon/undistracted/
- https://addons.mozilla.org/addon/socialfocus/
- https://addons.mozilla.org/firefox/addon/scrollblock/
- https://addons.mozilla.org/addon/focus-tube/
- https://addons.mozilla.org/firefox/addon/relockin/
- https://addons.mozilla.org/firefox/addon/reclaim-focus/
- https://addons.mozilla.org/firefox/addon/leechblock-ng/ and reviews feed https://addons.mozilla.org/api/v5/ratings/rating/?addon=leechblock-ng
- https://addons.mozilla.org/firefox/addon/blocksite/ and https://addons.mozilla.org/en-US/firefox/addon/blocksite/reviews/?score=1
- https://addons.mozilla.org/firefox/addon/one-sec/ and reviews feed https://addons.mozilla.org/api/v5/ratings/rating/?addon=one-sec
- https://addons.mozilla.org/firefox/addon/intentional/
- https://addons.mozilla.org/firefox/addon/stayfree/
- https://addons.mozilla.org/addon/freedom-website-blocker/
- https://addons.mozilla.org/addon/screenzen-blocker/
- https://addons.mozilla.org/firefox/addon/antigram-bloquea-reels-instagr/
- https://addons.mozilla.org/addon/untrap-insta/
- https://addons.mozilla.org/addon/instagram-focus10/
- https://addons.mozilla.org/ja/firefox/addon/reels-off/
- https://addons.mozilla.org/firefox/addon/youtube-unshortify/ ; https://addons.mozilla.org/addon/youtube-shorts-redirect/
- https://addons.mozilla.org/firefox/addon/focusguard-stopdoomscrolling/ ; https://addons.mozilla.org/firefox/addon/sage-stopdoomscrolling/
- https://addons.mozilla.org/firefox/addon/website-time-tracker-extension/
- https://addons.mozilla.org/firefox/addon/rize/
- https://addons.mozilla.org/firefox/addon/intentionai/

GitHub and vendor sites
- https://github.com/amitbl/blocktube
- https://github.com/gijsdev/ublock-hide-yt-shorts ; https://github.com/i5heu/ublock-hide-yt-shorts ; https://github.com/gluester/ublock-hide-yt-shorts-and-playables-and-other-garbage
- https://github.com/MaybeItsSoftware/intention
- https://one-sec.app/browser-extension
- https://freedom.to/plans ; https://support.freedom.to/en/articles/13764747-what-s-included-in-free-and-premium-plans
- https://www.rescuetime.com/features
- https://docs.rize.io/automatic-tracking/tracking-websites
- https://timingapp.com/browser-time-tracking
- https://www.ycombinator.com/launches/KxS-clearspace-earn-your-screen-time-with-exercise
- https://sensortower.com/page-stayfocusd-privacy ; https://sensortower.com/stayfree-privacy

Reviews and reporting
- https://www.tooltivity.com/extensions/stayfocusd-website-blocker-and-focus-timer
- https://www.cisdem.com/resource/blocksite-review.html
- https://makerstack.co/reviews/freedom-review/
- https://www.theregister.com/2026/02/11/security_researcher_287_chrome_extensions_data_leak/
- https://hackread.com/chrome-extensions-harvest-browsing-data-37m-users/
- https://www.gigazine.net/gsc_news/en/20260216-ublock-hide-youtube-shorts
- https://www.insidehook.com/daily_brief/health-and-fitness/one-sec-best-producitivity-app
