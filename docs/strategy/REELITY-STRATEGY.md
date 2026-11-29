# Reelity: competitive analysis, innovation and strategy

*Draft 1, 29 November 2026. Written from the CEO, product and architecture point of view. Underlying research (about 110 products
and 60 studies, with every source): [mobile apps](research/mobile-apps.md) · [browser extensions](research/extensions.md) ·
[science and market](research/science-and-market.md).*

---

## বাংলায় সারসংক্ষেপ

**আমরা কোথায় আছি।** Reelity এখন একটা চালু browser extension, আর Android app-এর ভিত্তি তৈরি হয়েছে। Reelity চারটা app-এ
(YouTube Shorts, Instagram Reels, TikTok, Facebook Reels) প্রতিটা reel আলাদা করে গোনে। এর সাথে আছে সময়ভিত্তিক pattern map,
টাইপ-করা বাক্য আর অপেক্ষার মাধ্যমে বাধা, বারবার unblock করলে কয়েক ঘণ্টার lockout (বাজারে এটা আর কারও নেই), আর পরীক্ষা দিয়ে
প্রমাণিত "কোনো ডেটা বাইরে যায় না"। এই সবকিছু একসাথে বাজারে আর কারও নেই।

**বাজারের বাস্তবতা।** প্রায় ১১০টা প্রতিদ্বন্দ্বী দেখা হয়েছে। বেশিরভাগই ছোট, নতুন (২০২৫-২৬), ২০ হাজারের কম install।
ভালো লাগার কারণগুলো একই: শুধু reel অংশ বন্ধ করা কিন্তু message চালু রাখা, কষ্টসাধ্য unlock, সীমিত বিরতি, চোখে দেখা যায় এমন
গণনা, আর বিনামূল্যে বা এককালীন দাম। খারাপ লাগার কারণগুলোও একই: হঠাৎ subscription, সহজে ফাঁকি দেওয়া যায়, চুপচাপ কাজ
বন্ধ হয়ে যাওয়া, অপরাধবোধ জাগানো streak, আর "privacy" বলে গোপনে analytics পাঠানো। বাংলা ভাষায় কোনো reel blocker পাওয়া যায়নি।

**বিজ্ঞান কী বলে।** অ্যাপ খোলার আগে ছোট একটা বিরতি ব্যবহার অনেক কমায়, আর "বেরিয়ে যাও" বোতামটাই সবচেয়ে কার্যকর।
যে সীমা সত্যিই থামায়, তা ব্যবহার প্রায় ১৭% কমায়। কিন্তু মানসিক সুস্থতার উন্নতি সামান্য, তাই অতিরিক্ত দাবি করা যাবে না।
মোট মিনিটের চেয়ে "নিয়ন্ত্রণ হারিয়ে দেখা" বেশি গুরুত্বপূর্ণ। মানুষ ধীরে ধীরে সেটিং ঢিলে করে ছেড়ে দেয়, তাই টিকে থাকাই আসল
লড়াই। একটা app বন্ধ করলে সময় অন্য app-এ সরে যায়।

**কৌশল (এক লাইনে):** *"সবচেয়ে বিশ্বস্ত, সবচেয়ে বুদ্ধিমান reel coach: যা শুধু থামায় না, নিয়ন্ত্রণ ফিরিয়ে দেয়; সম্পূর্ণ ফোনের
ভেতরে, বাংলায়, বিনামূল্যে।"*

**সবচেয়ে গুরুত্বপূর্ণ ১০টা পরবর্তী ফিচার:**
1. চার app মিলিয়ে একটাই "আজকের reel budget"
2. message বা search চালু রেখে শুধু reel অংশ বন্ধ, আর বন্ধুর পাঠানো reel দেখার সুযোগ
3. ক্রমে বাড়তে থাকা বাধা, যাতে প্রতিটা reel একটু বেশি "দামি" হয়
4. সেটিং ঢিলে করলে তা কাল থেকে কার্যকর হবে, আর কড়া করলে সঙ্গে সঙ্গে
5. "Control score": মিনিট নয়, বারবার খোলা আর রাত জাগার মতো নিয়ন্ত্রণ হারানোর ধরন
6. ঘুমের সময়ের বিশেষ মোড
7. সার্ভিস বন্ধ হলে সতর্কতা, আর ফোনের ব্র্যান্ড অনুযায়ী সমাধান-গাইড
8. ইন্টারনেট ছাড়াই অফলাইন কোড দিয়ে বন্ধুর জবাবদিহি (accountability partner)
9. extension-এ feed-এর Shorts/Reels অংশ লুকানো, আর ব্যবহারকারীকে Subscriptions/Following-এ পাঠানো
10. পূর্ণ বাংলা, ছোট app, শূন্য ডেটা খরচ

**আয়ের মডেল।** মূল সবকিছু চিরকাল বিনামূল্যে। শুধু ঐচ্ছিক এককালীন "Supporter" আনলক, যদি Play billing ইন্টারনেট permission
ছাড়া সম্ভব হয়। এর সাথে GitHub Sponsors বা দান। Subscription নয়।

**সবচেয়ে বড় ঝুঁকি:** Android Accessibility-র ওপর নির্ভরতা, আর platform-গুলোর নিজস্ব timer। সমাধান হলো বিভিন্ন সংকেত মিলিয়ে
শনাক্ত করা, Usage-access fallback, সার্ভিসের সুস্থতা পাহারা, আর শক্তিশালী browser extension।

---

## 1. Executive summary

**Position today.** Reelity combines four things no competitor combines: real **per-reel counting** across YouTube, Instagram,
TikTok and Facebook; **friction that works** (wait plus typed sentence, 5-minute breaks); **strikes that turn into an hours-long
lockout**; and **provable privacy** (no network permission, enforced by tests, open source). The closest look-alikes
(ReelCounter, Thumbo, Reelax, TickTock) have a few thousand users or fewer and cover fewer apps.

**The market.** The category is real but small and indie-heavy. Opal is the scaled player (about US$10M ARR, freemium);
one sec, ScreenZen, Brick, Clearspace and dozens of 2025-26 newcomers fight over the same users. The platforms now ship their
own timers: YouTube's Shorts limit (it can be 0 minutes), Instagram teen limits, TikTok prompts and Android 17's Pause Point.
Those built-in timers are easy to dismiss, which is the gap Reelity fills: **enforcement, counting across apps, and a coach,
not a timer.**

**What the evidence says.**
- Friction changes behaviour, and an easy "leave" button is the most effective part.
- Limits that actually stop you cut use by about 17%.
- Wellbeing gains are small. We will not claim mental-health benefits.
- Compulsive patterns matter more than minutes.
- People drift to weaker settings and quit, so **retention is the battleground**.

**Strategy.** Become *the most trusted, smartest reel coach*. Keep the hard core (friction, strikes, lockouts) and wrap it in
features that keep people using it: intent-aware exceptions, one budget across apps, delayed loosening, a "control score",
honest reliability alerts, and accountability without a server. Win Bangladesh and South Asia first: Bangla, Facebook Lite and
TikTok Lite, budget phones, zero data cost.

**Business model.** The complete core stays free forever. Add an optional one-time Supporter unlock only if Play Billing can
ship without the INTERNET permission, plus donations and grants. No subscriptions.

**Top ten next features** (details in section 6):
1. A unified reel budget across apps.
2. Reel-only blocking with intent exceptions.
3. Escalating friction.
4. Delayed loosening (commitment).
5. A control score.
6. A bedtime window.
7. A service-health guardian.
8. An offline accountability partner.
9. Feed hiding and redirects in the extension.
10. Bangla-first, offline and lightweight.

---

## 2. Where Reelity stands

| Area | Today |
|---|---|
| Browser extension | Released (1.4.0). Counting, island counter, dashboard with patterns, limits and nudges, per-app blocking, 3 levels, breaks, strikes and lockouts, focus, schedules, hard limit, Shorts as videos. |
| Android | M0 done (project, CI, shared rule tests). M1 detection spike built; on-device test pending (Play Protect blocked sideload on a work-managed phone). |
| Engineering | Shared rules with test vectors across both products, strict CI, no-network checks, release automation. |
| Brand | New name and logo (Reelity), public repo, MIT. |

**Unique today:** strikes leading to a timed lockout; counting *videos and* time on four apps; a cross-device story (extension
plus Android); network-free and verifiable.
**Not unique:** "privacy-first/offline" is also claimed by DoomLock (no INTERNET), Scrolless and AwayDoomscrollin' (open
source). Privacy must become **provable**: reproducible builds, F-Droid, a public permission list, tests.

---

## 3. Competitive landscape

### 3.1 Segments

| Segment | Examples | How they work | Threat to Reelity |
|---|---|---|---|
| Short-video specialists (Android) | ScrollGuard, Scrolless, DoomLock, Focsy, Decafly, ReelCounter, Thumbo, Reel Killer, Scrolln't, AwayDoomscrollin', Zero Scroll | Accessibility service; block the Reels/Shorts surface; timers; some count | **High**: same niche, mostly tiny, quick to copy each other |
| iOS reel blockers | StopScroll, UNDOOMED, ScrollGuard iOS, Unscroll | Own browser or Safari extension (iOS cannot block inside native apps) | Low for now (Android first) |
| Mindful-pause apps | one sec, ScreenZen, Opal, Clearspace, Jomo | Pause before opening, effortful unlocks, schedules, freemium | **Medium-high**: well funded or loved, broad |
| Hardware/commitment | Brick, Halo, Bloom | NFC tag needed to unlock | Low; shows that people pay for commitment |
| General trackers/blockers | Digital Wellbeing, StayFree, ActionDash, YourHour, Regain, AppBlock, Freedom, Forest, Lock Me Out | Time per app, app-level limits | Medium: default choice for many |
| Browser extensions | Unhook (about 1M), Remove YouTube Shorts, DF Tube, News Feed Eradicator, LeechBlock, BlockSite, StayFocusd, Intentional, Mindful Browsing | Hide feed elements, redirect, block URLs, quotas | Medium: big installs, but they do not count reels |
| Platform features | YouTube Shorts timer, Instagram teen accounts, TikTok screen-time tools, Android 17 Pause Point | Built in, easy to dismiss | **High for "simple timer" users** |

### 3.2 The players that matter

| Product | Model | Standout | Weakness we can exploit |
|---|---|---|---|
| **one sec** | Subscription (was one-time) | Pause before opening; peer-reviewed study | Users learn to tap through in about 2 weeks; analytics SDKs; paywall |
| **Opal** | Freemium subscription | Polished, sessions, "Resistance" | Subscriptions, iOS-first, tracking identifiers |
| **ScreenZen** | Free, donations | Growing waits, limited unlocks, loved | General purpose, no reel counting |
| **ScrollGuard** | Freemium | Reel-only blocking, limited pauses, partner password | Firebase analytics; filters behind a paywall |
| **Scrolless** | Free, open source | DM-reel exception, interval timer | Smaller feature set, no counting |
| **DoomLock** (ex-NoScroll) | Freemium | No INTERNET permission, "no streaks, no guilt" | No counting, no lockout economy |
| **ReelCounter / Thumbo** | Free/freemium | Live counter, limits by count | Few apps, tiny, no friction depth |
| **Unhook** (extension) | Free | Hides Shorts and recommendations, about 1M users | No counting, no limits, YouTube only |
| **LeechBlock NG** | Free, open source | Powerful rules, lockdown, delays | Complex, not reel-aware |
| **YouTube Shorts timer** | Built in | 0-minute option removes Shorts | Only YouTube; a dismissible reminder for adults |

Full matrices of 58 mobile and 45 extension features are in the research files.

---

## 4. Feature gap analysis

Legend: ✅ Reelity has it · 🟡 partial · ❌ missing. Priority: **P1** next 2 releases, **P2** within 6 months, **P3** later or maybe.

### 4.1 Detection and blocking

| Feature (who has it) | Reelity | Priority | Note |
|---|---|---|---|
| Block only the reel surface, keep DMs and search (ScrollGuard, Scrolless, most) | ✅ ext · 🟡 Android | P1 | Android design does this; ship it in M4 |
| Allow a reel sent in a chat, or one opened on purpose (Scrolless, AwayDoomscrollin') | ❌ | **P1** | Intent exceptions cut "I need it" frustration |
| Hide the Shorts shelf, Reels tab and Explore inside feeds (Unhook, many extensions) | ❌ | **P1 ext** | Extension: cosmetic hiding with no extra permission |
| Redirect to a calm destination: Subscriptions, Following, Messages (Unhook, Antigram, WallHabit) | 🟡 (Shorts as videos) | P1 | A "go here instead" setting per app |
| Cover Explore, Stories, Snapchat Spotlight, LinkedIn/X video | ❌ | P2 | After the four core apps are solid |
| Lite apps: Facebook Lite, Instagram Lite, TikTok Lite | ❌ | **P1 (BD)** | Big in Bangladesh; "app time only" fallback |
| Detection that survives app updates: structure or layout, not just ids (Scrolln't, AwayDoomscrollin') | 🟡 planned | **P1** | Multi-signal detector (section 6, D2) |
| Whole-app block (Focsy, Reel Killer "nuke") | ❌ | P3 | Optional; most users prefer feed-only |
| iOS support | ❌ | P3 | Safari extension route only |

### 4.2 Friction and commitment

| Feature | Reelity | Priority | Note |
|---|---|---|---|
| Wait plus typed sentence | ✅ | - | In the winning group |
| Growing waits within a session or day (ScreenZen, Decafly, Opal) | ❌ | **P1** | Stops "tap-through" learning |
| Limited pauses or unlocks (ScrollGuard, ScreenZen) | ✅ (strikes) | - | Ours escalate into a lockout, which is unique |
| Other effortful unlocks: math, holding a button, puzzles | ❌ | P3 | Keep sentence; maybe a "hold to continue" for gentle |
| Loosening takes effect later; tightening is instant (Allcott evidence) | 🟡 (challenge) | **P1** | Cooling-off: "applies tomorrow" |
| PIN or partner-held password (ScrollGuard, LeechBlock) | ❌ | P2 | Offline partner code (section 6, C3) |
| Prevent uninstall or tamper | ❌ | ✋ Avoid | Play policy risk; looks like parental control |

### 4.3 Tracking, insight and coaching

| Feature | Reelity | Priority | Note |
|---|---|---|---|
| Count videos and time | ✅ | - | Rare in the market |
| Live counter overlay (Thumbo, ReelCounter, YourHour) | ✅ ext · ❌ Android | P2 | Android v1.1 (review risk lower after approval) |
| Counter changes colour near the limit (ReelCounter) | 🟡 (glow) | P1 | Blue, then amber, then red; cheap |
| One combined budget across apps (evidence: substitution) | 🟡 (limits are global) | **P1** | Make it the headline number |
| Compulsion signals: quick re-opens, late night, longest run | ❌ | **P1** | "Control score" (section 6, B1) |
| Bedtime window (Instagram sleep mode precedent) | ❌ | **P1** | Schedule template plus softer UI at night |
| Weekly reflection or check-in ("Do you feel more in control?") | ❌ | P2 | Local only |
| Busiest-hour pattern map | ✅ | - | Extend with "risk hours" prediction |
| Home-screen widget | ❌ | P2 | Android: Glance-free RemoteViews to stay light |

### 4.4 Reliability, trust and reach

| Feature | Reelity | Priority | Note |
|---|---|---|---|
| Alert when the service is killed, plus OEM guides (AwayDoomscrollin') | 🟡 designed | **P1** | Number-one silent-failure cause |
| Usage-access fallback mode (time per app) | 🟡 designed | P1 | Works even when accessibility is off |
| No analytics SDKs, no INTERNET | ✅ | - | Make it provable (F-Droid, reproducible builds) |
| Bangla | 🟡 strings ready | **P1** | No competitor offers Bangla |
| Free or one-time pricing | ✅ | - | Keep |
| Cross-device (desktop plus phone) | 🟡 separate | P2 | Optional manual sync via QR, no server |
| Social: friends, squads, battles (Thumbo, Jomo) | ❌ | P3 | Only as optional, offline-first |

---

## 5. Principles (from the evidence) that every feature must respect

1. **Make the exit the hero.** "Leave" is the largest, first button. Messages alone do not work.
2. **Easy to set strong, slow to weaken.** Strengthening is instant; loosening waits (cooling-off).
3. **No shame.** No broken streaks, dead trees or "brain rot" talk. Use "4 of the last 7 days within your goal" and a fresh
   start tomorrow.
4. **Measure control, not just minutes.** Compulsive patterns matter more than totals.
5. **Default gentle, opt into strict.** Hard defaults raise drop-out. Offer strictness after a few days.
6. **Count everything together.** One budget, so time does not leak to the next app.
7. **Honest claims only.** "Helps you watch fewer reels," never "fixes your mental health."
8. **Privacy is provable.** No network, no SDKs, open source, tests that fail on any network code.
9. **Reliability is a feature.** If protection stops, say so loudly and help fix it.

---

## 6. Innovation: ideas that make Reelity smarter and more reliable

Each idea is privacy-safe (on-device, no network). Effort: S = days, M = 1-2 weeks, L = 3+ weeks.

### A. Smarter friction

- **A1. Speed bumps (P1, M).** Inside a reel session each reel after the budget adds a small, growing delay (1 s, 2 s, 4 s)
  before it plays, with a calm "still here?" line. It is harder to tune out than a pop-up.
- **A2. Intent gate (P1, M).** On opening a reel surface, three chips: *"Watch what a friend sent"*, *"10 minutes of fun"*,
  *"Just scrolling"*. A friend's reel opens one video only. "10 minutes" starts a visible timer. "Just scrolling" leads to the
  normal friction. It turns blocking into a conscious choice and fits the one sec evidence (an easy, dignified exit).
- **A3. Delayed loosening (P1, S).** Lowering a level or raising a limit takes effect tomorrow, unless the user does the full
  challenge now. Tightening is immediate. This directly answers settings drift.
- **A4. Friction that matches the moment (P2, M).** Stricter during the user's own risk hours (from the pattern map) and the
  bedtime window, gentler at lunch. A "smart level" that adapts within the level the user chose.

### B. Coaching and insight

- **B1. Control score (P1, M).** A daily 0-100 score from quick re-opens (within 2 minutes), late-night reels, the longest
  unbroken run, the share of breaks ended early, and budget kept. The trend is shown next to reels and minutes. It is the
  number to improve, and it reflects compulsion (the evidence), not only time.
- **B2. Run summaries (P1, S).** When a reel run ends: *"23 reels in 11 minutes. Good place to stop?"* A soft and short
  mirror, not a lecture.
- **B3. Risk-hour heads-up (P2, S).** From the pattern map: *"Your usual reel time is 10-11 pm. Want a softer budget
  tonight?"* At most once a day.
- **B4. Replacement list (P2, S).** On the block screen, the user's own "instead" ideas (walk, call someone, read 2 pages),
  written in onboarding. Shown, never nagged.
- **B5. 66-day journey (P2, M).** A gentle progress view toward the habit horizon (median 66 days), with milestones at days 14,
  30 and 66. It celebrates days in control, and a missed day doesn't break anything.
- **B6. Weekly reflection card (P2, S).** A private summary card, which the user can share through the Android share sheet
  (still no INTERNET).

### C. Commitment and accountability, with no server

- **C1. Focus seasons (P2, S).** Templates for exams (SSC/HSC/university), Ramadan nights, work sprints: a schedule plus a
  stricter level for N days, with a single tap to start.
- **C2. Commitment letter (P3, S).** The user writes a short note to their future self at onboarding. It is shown on the block
  screen during a lockout.
- **C3. Offline accountability partner (P2, M), innovative.** A friend installs Reelity (or uses a small web page that works
  offline) and both phones scan a QR once to share a secret. Unlocking a protected setting needs a 6-digit code from the
  friend's phone, computed TOTP-style from the shared secret and time, **with no server and no internet**. Commitment without
  accounts, which nobody else offers.
- **C4. Share-sheet pacts (P3, S).** Two friends agree a budget and exchange weekly cards through any messenger. It is social
  without being a social network.

### D. Reliability engineering (the moat)

- **D1. Service guardian (P1, M).** It detects when the accessibility service stops, Usage-access stops, or detection confidence
  drops (an app updated), shows a clear "protection paused" notification, and opens a 2-tap fix guide per brand (Xiaomi,
  Samsung, vivo, realme, Oppo, TECNO, Infinix, itel, Nothing).
- **D2. Multi-signal detector (P1, L).** It combines view ids, class names, layout shape (a full-screen vertical pager with one
  video), scroll and paging rhythm, and the window type. It uses confidence scores and needs two signals to block. Rules ship as
  versioned "detector packs", with shared test fixtures recorded from real screens (M1 captures).
- **D3. Usage-access fallback (P1, M).** When accessibility is unavailable (Advanced Protection, policy, user choice), Reelity
  still tracks time per app and enforces app-level limits. It is less precise but never useless.
- **D4. Self-test (P2, S).** "Check my protection": the app walks the user through opening Shorts and confirms detection
  live.
- **D5. Provable privacy (P2, M).** Reproducible builds, F-Droid listing, a published permission manifest, and a CI badge
  "network code: none".

### E. Reach and delight

- **E1. Bangla-first (P1, M).** Full UI, onboarding, sentences and help in Bangla, written naturally rather than machine
  translated. Bangladeshi brand guides. Exam-season templates.
- **E2. Lite-app support (P1, M).** Facebook Lite, TikTok Lite and Instagram Lite detection, or labelled "app time only".
- **E3. Tiny and offline (ongoing).** Release under 4 MB (2.1 MB today), zero data, works on Android 8+.
- **E4. Extension feed cleaner (P1, M).** Hide the Shorts shelf, Reels tab, Explore grid and "Up next" Shorts. Redirect to
  Subscriptions/Following. Optional per site.
- **E5. Colour-shifting counter and haptics (P1, S).** Blue, then amber, then red, with a soft vibration at 80% on Android.
- **E6. Widget (P2, M).** Reels today, budget left, the control score.

### F. Explore later (P3)

- **F1. On-device "reel vs not-reel" model** (a tiny TFLite model on layout features, never pixels or text) if rules prove
  brittle.
- **F2. Research mode** with a university partner: an opt-in export, a pre-registered study, independent analysis. It builds
  credibility without telemetry.
- **F3. Desktop apps** (YouTube desktop is already covered by the extension).
- **F4. Family mode** without parental-control behaviour: shared goals, not surveillance. Policy review first.

---

## 7. Product strategy

**Positioning:** *"Reelity: know your scroll, stay in control."* The trustworthy reel coach. It counts, nudges and, when you
ask it to, holds the line, and nothing leaves your phone.

**Primary audience (launch):** Bangladeshi and South Asian students and young adults (18-30) on mid-range Android phones who
lose hours to TikTok, Facebook Reels and Shorts. **Secondary:** privacy-minded professionals worldwide (desktop extension plus
Android).

**Why we win:**
1. Counting reels across apps.
2. Friction plus strikes plus lockouts, which no one else has.
3. Provable privacy.
4. Bangla and budget phones.
5. Free core.
6. Reliability we actually monitor.

**Business model:**
- The core stays free forever.
- An optional one-time Supporter unlock (themes, widgets, extra schedules, advanced charts), only if billing can ship without
  INTERNET. Otherwise the Android app stays fully free.
- GitHub Sponsors and open-source grants.
- No ads, no data sales, no subscriptions.

**Go-to-market (Bangladesh first):**
- A Play Store listing in Bangla and English, with honest screenshots.
- University clubs and student influencers ("exam season" campaign).
- A Facebook/TikTok explainer in Bangla. The irony is fine if it is honest and useful.
- Tech press: "a Bangladeshi open-source app that counts your reels."
- Ratings: ask for a rating only after a good week, never after a block.

---

## 8. Roadmap

Android milestone details are in [docs/android/ROADMAP.md](../android/ROADMAP.md). This adds the product layer.

| Phase | Window | Extension | Android | Gate to move on |
|---|---|---|---|---|
| **Now: Foundation** | Dec 2026 - Jan 2027 | E4 feed cleaner, E5 colour counter, A3 delayed loosening, Bangla UI | M1 detection on real phones (needs a non-managed phone or the Play internal track); D2 detector from captures; D1 guardian skeleton | Detection at least 95% on 4 apps on 3 brands |
| **Next: MVP** | Feb - Mar 2027 | B1 control score, B2 run summaries | M2 counting plus dashboard, onboarding (6 screens), Bangla, D3 Usage fallback, E2 Lite apps | Closed test starts (12+ testers, 14 days) |
| **Then: Habit engine** | Apr - May 2027 | A2 intent gate (web), A1 speed bumps | M3 limits plus nudges, M4 blocking with levels, A1-A3, bedtime window, E5 | Play approval of the accessibility declaration |
| **Launch** | Jun 2027 | Store listings (Chrome, Edge, Firefox) | M5-M6 production, staged rollout | Crash-free 99.5%; rating at least 4.3 |
| **Grow** | H2 2027 | C3 offline partner, B5 66-day journey, widget | C1 focus seasons, C3, E6 widget, D5 F-Droid | 30-day retention with protection on at least 35% |

**MoSCoW for the Android v1.0 launch**
- **Must:**
  - Counting on 4 apps
  - One budget
  - Reel-only block with 3 levels, breaks and strikes
  - Delayed loosening
  - Service guardian
  - Usage fallback
  - Bangla
  - Disclosure and declaration
- **Should:**
  - Intent gate
  - Speed bumps
  - Control score
  - Bedtime window
  - Lite apps
- **Could:**
  - Widget
  - Partner code
  - Focus seasons
  - Reflection cards
- **Won't (v1):**
  - iOS
  - Whole-app blocking
  - Social network
  - Uninstall protection
  - Any cloud

---

## 9. How we measure success, without telemetry

**On the device (shown to the user, never sent):**
- Leave taps divided by block-screen views.
- Reels per day compared with the user's first-week baseline, at days 14, 30 and 66.
- Days within budget.
- Control score trend.
- Settings drift.
- Late-night minutes.

**For the product (aggregate, from the store, no SDK):**
- Installs, uninstalls, 30-day retention, ratings and review themes (Play Console).
- The share of users who keep blocking on after 30 days, our north-star metric (estimated from opt-in closed-test exports).

**Targets (benchmarks, not promises):**
- 30-50% fewer reel opens by week 6 among active users.
- 15-20% less time in the targeted apps.
- A rating of 4.3 or more.
- Fewer than 3% of reviews mentioning a broken block.

---

## 10. Risks and mitigations

| Risk | Likelihood / impact | Mitigation |
|---|---|---|
| Play rejects the accessibility use | Medium / high | Narrow scope, prominent disclosure, clean declaration and video, closed-track policy probe early, Usage-access fallback (D3) |
| Android 17 Advanced Protection or OEMs kill the service | High / medium | Guardian (D1), brand guides, honest "protection paused" alerts |
| Apps change screens and detection breaks | High / medium | Multi-signal detector (D2), fast release cycle, self-test (D4) |
| Platforms' own timers make us look redundant | Medium / medium | Lead with counting across apps, enforcement, coaching, privacy |
| Users drift and quit | High / high | Delayed loosening, gentle defaults, no shame, control score, 66-day journey |
| Sideloading blocked (as seen on the owner's phone) | Certain for test builds | Play internal/closed testing tracks for all testers |
| Billing adds INTERNET | Certain if Play Billing is used | Keep Android free, or prove the permission can be removed; donations off-app |
| Over-claiming health benefits | Low / high (trust) | The copy rule in principle 7 |
| Copycats | High / low | Speed, Bangla, open source, community; the moat is reliability and trust |

---

## 11. Decisions for the owner

1. **Approve the strategy direction:** "trusted reel coach, Bangladesh first, free core". Yes / change.
2. **Top-10 feature list (section 1):** keep, reorder, add or remove.
3. **Business model:** free core plus an optional one-time Supporter (only if INTERNET-free), or completely free.
4. **Testing route:** create the Play developer account now (issue #8) so all testing uses the Play testing tracks, since
   sideloading is blocked on managed phones.
5. **Partner code (C3) and intent gate (A2):** build in v1, or after launch.
6. **Who writes or reviews the Bangla text.**

---

*Next step after approval: turn the chosen items into GitHub issues under milestones (M2-M6 plus "Extension 1.5"), each with
acceptance criteria, then continue M1 detection.*
