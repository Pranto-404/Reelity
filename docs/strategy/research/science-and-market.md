# Reelity: the science and the market (research brief, late November 2026)

Written 2026-11-29 by the research strategist. Read with `README.md` and `docs/android/ARCHITECTURE.md` sections 1-3.
Scope: what the evidence says about short-video overuse and the tools that fight it, what users want from blockers, the
market and its rules, and what is special about Bangladesh and South Asia. Each claim carries an evidence grade:

- **Strong**: randomised trial(s) with objective measures, preregistered, or a meta-analysis of RCTs.
- **Moderate**: one decent RCT, a large longitudinal cohort, or a consistent set of smaller trials.
- **Weak**: cross-sectional, small, short, self-report only, unreplicated, or a vendor/press claim.
- **[CoI]**: a study funded, co-authored or run with the company whose product it tests.

Numbered sources [n] are at the end. Where only press coverage or an abstract was available, the text says so.

---

## Summary in ten lines

1. **Friction works on behaviour, not (yet proven) on wellbeing.** A short pause before opening an app cuts openings a lot
   (one sec: -57% opens after 6 weeks [1][CoI]); the part that mattered most was the **easy "leave" button**, not the
   message [1]. Self-set limits that actually stop you cut use ~17% (Allcott et al., AER 2022 [4], Strong).
2. **Reducing use gives small, inconsistent wellbeing gains.** Meta-analysis of 32 RCTs: g = 0.17 [8]; abstinence-only
   meta-analysis: null [9]; a 2026 four-study replication with iPhone users found no benefit and very poor adherence [12].
   Blocking *all* mobile internet for 2 weeks did help (PNAS Nexus 2025 [6]), but most volunteers did not comply.
3. **"How compulsively" matters more than "how long".** Addictive-use patterns, not total screen time, predict youth
   suicidality (JAMA 2025 [15]) and poorer attention (Psych Bulletin 2025 [14]).
4. **People drift to weaker settings and quit** (HabitLab: over half end with no interventions on [18]); stricter or
   rotating interventions work better but raise attrition [17]. Retention is the real battleground.
5. **Blocking one app shifts time to similar apps** (Instagram block -> +22% other social apps [20]). Count short video
   across all apps together.
6. **Market**: the category is real but small and indie-heavy. Opal: ~$10M ARR, 1M DAU, freemium (2026 [26]); one sec:
   indie, no investors, moved from one-time to subscription [27]; Brick and Bloom sell $40-59 hardware [29][30];
   ScreenZen is donation-funded [31]. No big 2025-26 acquisition found.
7. **Platforms now ship their own timers** (YouTube Shorts timer Oct 2025, Instagram teen limits, TikTok limits and
   badges) and regulators target addictive design (EU TikTok preliminary finding Feb 2026; Digital Fairness Act proposal
   Nov 2026). Built-in timers are dismissible; that is Reelity's gap.
8. **Bangladesh**: TikTok ad reach 68.3M adults, larger than Facebook (64.1M); YouTube 54.3M; Instagram only 11.0M
   (DataReportal, Oct 2026 [40]). Android 11+ is ~88% of devices [42]. Google Play takes essentially cards only.
9. **Paying is hard in Bangladesh, and Play Billing v6+ silently adds the INTERNET permission** [48], which collides with
   Reelity's core promise. Any paid tier must be tested against the merged manifest.
10. **Biggest risk**: total dependence on the Accessibility API (Play policy, Android 17 Advanced Protection, OEM killers,
    changing view ids), while the platforms' own tools absorb the "simple timer" use case.

---

## 1. Behavioural science of short-video overuse and what works

### 1.1 Is short-video overuse harmful? (association, not cause)

| Finding | Evidence | Grade |
|---|---|---|
| Heavier short-form video use correlates with poorer cognition, r = -0.34; attention r = -0.38, inhibitory control r = -0.41. Measures that framed use as *addiction* showed stronger links than minutes or user/non-user. 71 studies, ~98k people. | Nguyen et al., *Psychological Bulletin* 2025 [14] | Moderate for correlation; **mostly cross-sectional**; cognition analysis rests on ~14 studies, all in China (per critics [14b]). Not causal. |
| In US preteens (ABCD cohort, ~4,300), **high or rising addictive-use trajectories** for social media and phones predicted suicidal behaviour and ideation (social media rising trajectory RR 2.14); **total screen time at baseline did not**. ~1/3 showed rising addictive social media use from ~age 11. | Xiao et al., *JAMA* 2025 [15] | Moderate (large cohort, longitudinal); observational, not causal. |
| Sensitivity windows: social media use predicted lower life satisfaction a year later at ages 11-13 (girls), 14-15 (boys) and 19 (both); low satisfaction also predicted more use (two-way). | Orben et al., *Nature Communications* 2022 [16] | Moderate; small average effects; observational. |
| Sleep: a systematic review of short-video studies found 5 harm, 1 benefit, 2 null; only one harm study adjusted for confounders. | JMIR preprint 2025/26 [19] | Weak (not peer reviewed; mixed). One Chinese cohort found short-video use *protective* against insufficient sleep in subgroups [19b]. |
| Short-video "addiction"/"dependence" scales now exist (15-item SVAS for middle-schoolers, *Sci Rep* 2025; Short-Video Dependence Scale, *JMIR* 2025, which argues "dependence" fits better than "addiction"; TikTok Addiction Scale; Problematic TikTok Use Scale). No standard definition, so **prevalence figures are not comparable**. | [21][22] | Moderate psychometrics; weak for prevalence. |
| Teens themselves: 45% say they spend too much time on social media (up from 36% in 2022); 44% have cut back; 48% think it is mostly bad for peers, only 14% for themselves. | Pew, April 2025 [23] | Strong as survey data (US only). |

**Take-away for Reelity**: talk about *control* and *compulsive patterns*, not "brain rot". Track the compulsive signals
(many short sessions, late-night sessions, re-opens right after closing) as well as minutes.

### 1.2 Interventions: what actually changes behaviour

| Intervention | Best evidence | Effect | Grade and caveats |
|---|---|---|---|
| **Friction / delay before opening** (one sec) | Grüning, Riedel, Lorenz-Spreen, *PNAS* 2023 [1]: 280 app users tracked 6 weeks + a randomised online experiment (N = 500). | Actual opens of target apps -57% after 6 weeks; attempts -37% vs week 1; users reported less time and more satisfaction. In the online experiment the **option to dismiss ("I don't want to open it") had the strongest effect**; the 10 s delay helped; **the deliberation message alone did not**. | Moderate. **[CoI]**: Riedel is the one sec developer. The field part had **no untreated control group** (self-selected users, regression to the mean possible). |
| Friction, long-term in the wild | Haliburton et al., CHI 2024 [2]: logs of 1,039 one sec users over ~13 weeks + survey of 249. | Fewer attempts over time, more intentional openings; users take breaks from the tool and **rebound quickly into overuse** when they return. | Moderate, **[CoI]** (developer data and co-authorship). |
| Gradual vs pop-up interventions on short-video infinite scroll | Meinhardt et al., IMWUT 2026 [3]: 7-day within-subject field study, N = 104. | A plain pop-up worked at first then "quickly lost impact"; a **visual gradual** friction (intensifying) held up longest; for **highly impulsive** users the explicit pop-up was best. | Weak-moderate (short, small). Directly about short video. |
| **Self-set limits that really stop you** (commitment device) | Allcott, Gentzkow, Song, *AER* 2022 [4]; Hamilton Project brief 2026 [5]. RCT, Phone Dashboard app. | Limit tool cut use of the targeted apps ~22 min/day (~17%); people **were willing to pay** for commitment; temporary bonuses had **persistent** effects (habit). Model: ~31% of social media use is due to self-control problems. | **Strong**. US adults. |
| Blocking all mobile internet (2 weeks) | Castelo et al., *PNAS Nexus* 2025 [6]: preregistered RCT, N = 467, crossover. | Screen time 314 -> 161 min/day; better wellbeing, mental health and sustained attention; part persisted 2 weeks after. | Moderate-strong, but **only 266 of 467 even installed the blocker**; compliers differed at baseline; participants knew the aim. Shows *big* reductions help; not that small ones do. |
| Greyscale | Zimmermann & Sobolev, *Cyberpsychol Behav Soc Netw* 2023 (N = 112) [7]; Holte et al. 2023 (N = 133) [7b]; Olson et al. 2022 [7c]. | -20 to -50 min/day screen time; unlocks unchanged; **no immediate wellbeing or academic effect**. Users stick with it least. | Moderate for short-term minutes; weak for durability. Needs `WRITE_SECURE_SETTINGS` on Android (a Reelity non-goal). |
| Goal setting alone | Zimmermann & Sobolev 2023 [7]; Monge Roffarello & De Russis, *TOCHI* 2023 (review/meta-analysis of digital self-control tools) [10]. | Goal setting weaker than friction; the TOCHI meta-analysis found tools reduce use but evidence is short-term and on convenience samples. | Moderate. |
| Self-monitoring only (dashboards, timers that just inform) | Bradley et al., *Clinical Psychological Science* 2026 [12] (4 studies, N = 644 + 229, iPhone Screen Time). | Adherence was terrible: ~10% kept to 30 min for even one week, <5% for two; over half never met a 60-min target with daily reminders. **No wellbeing benefit.** | Strong (replication). Information without a stop does little. |
| Implementation intentions ("If X, then I will Y") | General meta-analysis d ~ 0.65 across health behaviours (Gollwitzer & Sheeran 2006, not re-checked here). Phone-specific: a preregistered planning RCT found **no effect** on total smartphone time; self-efficacy mattered [11]. Wellspent app RCT 2026: -29 min/day on the worst app, no change in problematic use [11b]. | Weak for phones specifically. Cheap to add, do not expect much alone. |
| Social accountability | NUGU, CSCW 2015 (N = 62, 3 weeks) [24]: group version cut use more than solo version. | Weak (old, small, Korea). |
| Notification batching | Fitz et al., *Comput Human Behav* 2019, RCT N = 237 (India, Android) [13]. | Batching 3x/day improved attention, mood, control, stress; hourly did little; **no notifications at all raised anxiety/FoMO**. | Moderate. Reelity cannot batch others' notifications without a notification listener (deliberately absent). |
| Family / youth screen reduction | SCREENS cluster RCT, *JAMA Netw Open* 2024 (89 Danish families, 181 children) [25]. | 2-week leisure-screen cut to <=3 h/week reduced internalising problems, improved prosocial behaviour (moderate effect). | Moderate; small, open-label, short. |
| School phone bans | SMART Schools, *Lancet Regional Health Europe* 2025 (1,227 pupils, 30 schools) [26b]. | Restrictive policies **not** linked to better wellbeing, because total use outside school did not fall. | Moderate (cross-sectional). Shows that restricting one context leaks to others. |
| Platform deactivation (Facebook/Instagram, 6 weeks) | Allcott et al. 2024-26 (PNAS; AEJ: Policy) [17b]. | Wellbeing index +0.06 SD (Facebook, not significant at preregistered threshold), +0.04 SD (Instagram); effects concentrated in older users (FB) and young women (IG). | Strong design but **[CoI]-adjacent**: run in partnership with Meta (academic control of analysis). Tiny effects. |

### 1.3 Does cutting back improve wellbeing? (the honest answer: a little, sometimes)

- Burnell et al. 2025 (*SSM - Mental Health*), 32 RCTs, N = 5,544: restriction improved wellbeing, **g = 0.17**
  (95% CI 0.08-0.27), small and heterogeneous; many trials recruited people already motivated to cut down [8]. **Strong.**
- A 2025 *Scientific Reports* meta-analysis of **abstinence** (10 studies, N = 4,674): no effect on affect or life
  satisfaction [9]. Lemahieu et al. 2025 also null for affect [8]. A 2025 meta-analysis on depression found g = 0.25,
  with **reduction ~2x the effect of abstinence** (not significant) [9b]. Ferguson 2024: no average effect (contested).
- Bradley et al. 2026 replication of Hunt et al. 2018: no benefit, but people mostly did not cut down [12].
- **Implication**: reduction beats abstinence; big, sustained reductions are needed to see wellbeing changes; Reelity
  should not claim mental-health outcomes (also a Play listing risk).

### 1.4 Habits, relapse, backfire

- **Habit timeline**: Lally et al. 2010, 96 people, median 66 days to automaticity, range 18 to (extrapolated) 254 [27b].
  Singh et al. 2024 (*Healthcare*, 20 studies, only 4 measured time): medians 59-66 days, means 106-154, range 4-335;
  "21 days" is refuted [27c]. Moderate. **Measure success at 2-3 months, not 1 week.**
- **Drift to easier settings**: HabitLab (8,000+ users) users start with the hardest settings and weaken them; most
  expect to re-strengthen "soon" and ask to be reminded later; **over half end up with the extension installed and no
  intervention active**; occasional prompts help retention, frequent prompts raise attrition [18]. Rotating interventions
  cut time on sites by 34% but nearly **doubled attrition** [17]. Moderate.
- **Reactance and abandonment**: self-imposed constraints trigger backlash and abandonment; over-restrictive tools that do
  not match expectations get dropped (Schwartz et al., CHI EA 2021; JMIR Formative 2026) [28]. Weak-moderate (design work).
- **"What-the-hell" / abstinence-violation effect**: a perceived failure (broken streak, blown limit) can trigger a binge;
  self-compassion after a slip reduces it (Polivy & Herman dieting work; Marlatt & Gordon) [29b]. Moderate in diet/addiction
  research, untested for reels. The related "ego depletion" idea is contested after failed replications; do not build on it.
- **Substitution**: blocking Instagram raised time on other social apps by 22.4% (Aridor field experiment) [20];
  incentivised Facebook cuts leaked only ~6% to other social networks, Instagram cuts ~16% (BFI 2026) [20b]; UK teen pilots
  saw device switching to laptops and browsers [20c]. Moderate.

### 1.5 Youth vs adults

- Youth show the strongest *associations* (sensitivity windows 11-15; addictive-use trajectories) [15][16]; most
  *intervention* evidence is on students and adults [1][4][6][12]. Family-level and whole-day reductions work better than
  school-hours bans [25][26b].
- Play policy: Reelity is 18+ in the listing and cannot behave like parental control (no blocking uninstall) [33]. Teens in
  Bangladesh will still install it; design so it is safe and useful for them without targeting them.

---

## 2. What users want, and why they uninstall or bypass

Sources are mostly user forums, app-store summaries and vendor help pages (Weak individually, consistent as a set), plus
the HCI studies above.

**Why people uninstall or bypass**
1. **Too easy to bypass**: "Ignore limit", turning off the permission, uninstalling, or switching to the browser ("browser
   fallback loop"); Samsung app timers removable without PIN [34][35]. Built-in tools are seen as weak for this reason.
2. **Too hard, too annoying**: over-strict settings provoke reactance; people weaken them and leave [18][28].
3. **Blocks the useful part**: blocking all of Instagram kills DMs and group chats. The most common request is "**block
   Reels/Shorts but keep the app**" (UNDOOMED, ScrollGuard, Nope, Scrolless, Decafly, Focsy, Sane Scrolling all sell exactly
   this) [36][37].
4. **Breaks silently on Android**: Xiaomi, POCO, Infinix, Tecno, Itel, Oppo kill or revoke accessibility services; blockers'
   help pages are full of "my accessibility keeps turning off" [38]. Matches ARCHITECTURE section 2 point 7.
5. **Paywalls and price shocks**: Opal reviews cite price, trial-to-charge surprise ($132 renewal thread) and bugs after
   redesigns; stricter "Deep Focus" mode is Pro-only [39].
6. **Detection lag after app updates**: resource ids change when YouTube/Instagram redesign; blockers need updates [37].
7. **Boring or preachy nudges get skipped** ("gentle zen bells never worked for me" - a developer of a strict blocker) [37];
   matches the PNAS finding that messages alone do nothing [1].

**What people love**
- Feed-only blocking that keeps messaging and search [36].
- A real stop with a small, honest way out (one sec's "leave" option; Bloom's 1-3 five-minute breaks) [1][30].
- Free and no account (ScreenZen's donation model is a common recommendation) [31].
- Visible progress (TikTok copied this with badges; Opal's gem animations) [45][26].

**Gaps Reelity can own**: reel-only blocking + counting across YouTube, Facebook, TikTok, Instagram (and Lite apps), works
offline, no account, Bangla, honest about limits, survives OEM battery killers.

---

## 3. Market, business models, policies and platform moves

### 3.1 Size and players (all revenue figures are company claims or third-party estimates: Weak)

- **No credible "digital wellbeing app" market report exists**; vendors' "mental health apps" figures ($6.5-9.9B in
  2025, 10-19% CAGR) disagree by 2x and are not this category [41]. Treat any TAM number with suspicion.
- **Opal** (iOS-first): $4.3M seed 2021; reported $10M raise (date/round unconfirmed); 1M DAU, 10M installs; ARR
  $5M -> $10M after moving from hard paywall to **freemium** (free users get 3 blocks/day), conversion fell 20% -> 9%;
  **two-thirds of DAU are students**; launched "Opal for Schools" [26][26c]. Price ~$60/yr, higher renewals reported [39].
- **one sec** (iOS + Android, indie, no investors): started one-time purchase, moved to subscription; lifetime $99.99,
  family lifetime $149; research partnerships (Max Planck, Stanford, Cambridge, governments); on Android it also removes
  in-app distractions (Reels, Shorts) [27][27d]. Third-party revenue estimates range $10K-80K/month (unreliable).
- **Brick** (NFC puck, ~$59): claims 500k+ active users, "multiple eight figures" revenue (founder claim, unverified)
  [29]. **Bloom** (steel card, $39): 60k+ units sold (founder claim) [30]. Hardware "status" products are a 2025-26 trend.
- **ScreenZen**: free, donation-supported, ~500k monthly users claimed [31]. **Clearspace**: YC W23, ~$500k pre-seed [32].
- **Android reel-only blockers** (direct competitors): Decafly (free blocking, no ads), Focsy, Scrolless (open source, 5K+),
  Scrolln't, Sane Scrolling, Shorts Blocker (GitHub), AwayDoomscrollin' (F-Droid), YourHour (Indian, 1M+ installs, added a
  "Reel Blocker"), Korean 도파민쉼터 [36][37][44]. Small download counts: the niche is crowded but nobody dominates.
- **Acquisitions**: none notable found for 2025-26. Historic: Life360 bought ZenScreen (2019), Aura bought Circle (~2021),
  Awareness Technologies bought Screen Time Labs (2016) [43]. Exits go to **family-safety** companies.
- Opal's CEO: only "a few dozen million" of ~5B smartphone users have ever used a screen-time app (2026) [26c].

### 3.2 Business models that work (and fit)

| Model | Who | Works because | Fit for Reelity |
|---|---|---|---|
| Freemium subscription | Opal, one sec, Jomo | Rich-country students and professionals pay $40-100/yr; free tier drives word of mouth | Poor in Bangladesh (cards only on Play); subscription for a tool that should make itself less needed invites churn and resentment. |
| One-time / lifetime | one sec (lifetime), early Opal | Fits "tool" mental model | Good, if Play Billing can ship without breaking "no INTERNET". |
| Donation | ScreenZen | Trust, word of mouth | Good for trust; Play forbids steering in-app users to outside payment for the developer (except tax-exempt charity) [47]; links on GitHub/website are fine. |
| Hardware | Brick, Bloom | Physical commitment, gifting, status | Not for a one-person team in Bangladesh. |
| B2B schools / workplaces | Opal for Schools | Institutions pay, students adopt | Needs admin consoles and accounts, which clash with no-network. Later, maybe as an offline "class pack". |
| Families / parental control | Life360, Aura, Bark | Parents pay; exits happen here | Play forbids using accessibility to stop uninstall; ARCHITECTURE makes this a non-goal. Keep it so. |
| Grants | NLnet/NGI-type funds for privacy-preserving open source (not checked for eligibility) | MIT, no tracking, public-interest | Plausible fit; check eligibility. |

**Price points seen**: $39-59 hardware; $60-100/yr subscriptions; $99-149 lifetime (US). Google lowered Bangladesh minimum
prices in 2021, so very low local prices are possible [46].

### 3.3 Store policies

- **Google Play Accessibility API**: allowed for non-accessibility tools with in-app prominent disclosure, affirmative
  consent, a declaration and a video; deterministic user-defined rules are allowed; autonomous, AI-driven actions are
  prohibited for non-tools; misuse leads to suspension [33]. Matches ARCHITECTURE section 3.
- **Play Billing**: from library v6 the merged manifest adds `INTERNET` (and `ACCESS_NETWORK_STATE`) [48]. Removing it
  with `tools:node="remove"` may or may not keep billing working (billing talks to the Play Store app by IPC, but this is
  unverified). **Must be tested before any paid feature.**
- **Payments policy**: in-app digital features must use Play billing; apps may not lead users to other payment methods
  (except programmes in some countries; tax-exempt donations are excluded from Play billing) [47].
- **Apple**: the Screen Time API (FamilyControls with individual authorisation, ManagedSettings, DeviceActivity) can shield
  whole apps and web domains, but **cannot see screens inside an app**, so true reel-only blocking is impossible natively on
  iOS; iOS reel blockers work through Safari or tricks [36][49]. This keeps Reelity's Android/desktop niche defensible.
- **Family Link / Digital Wellbeing**: Google's built-in app timers and parental controls cover whole apps only; users find
  them easy to bypass [34].

### 3.4 Platform moves (all company announcements, no independent evaluation)

- **YouTube**: daily Shorts feed timer from Oct 2025 (dismissible pop-up); supervised accounts can set 0-120 min, and 0
  removes Shorts; zero-minute option reported rolling out more widely in 2026 [45a].
- **Instagram Teen Accounts** (Sept 2024, expanded to Facebook/Messenger 2025; PG-13 content default Oct 2025): sleep mode
  22:00-07:00, 60-minute reminder; parents can set a hard 15 min-2 h limit [45b].
- **TikTok**: 60-minute default for under-18s with passcode to continue; Nov 2025 redesigned screen-time page with badges
  for staying within self-set limits; wind-down features [45c].
- These features **commoditise simple timers** but are soft by design, per-app, and controlled by the companies that profit
  from use; the EU said TikTok's tools were insufficient [50].

### 3.5 Regulation trends

- **EU**: DSA preliminary finding (6 Feb 2026) that TikTok's addictive design (infinite scroll, autoplay, push
  notifications, recommender) breaches the DSA, its screen-time tools insufficient; fines up to 6% of turnover; still
  open [50]. A similar preliminary finding against Meta is reported (July 2026, secondary source) [51]. **Digital Fairness
  Act proposal (11 Nov 2026)**: would let users turn off addictive features such as autoplay and streaks and ban dark
  patterns; not yet law [51]. DSA Article 28 minors guidelines (July 2025) also address addictive design.
- **UK**: Online Safety Act children's codes in force since July 2025 (age assurance, safer feeds); government 2026 pilots on
  teen social media restriction [20c].
- **US**: Virginia's 1-hour default for under-16s took effect 1 Jan 2026 (challenged by NetChoice); New York SAFE for Kids
  rulemaking ongoing; many state laws enjoined [52]. Ongoing addiction lawsuits against Meta (Mosseri testimony 2026) [30].
- **Australia**: under-16 ban since 10 Dec 2025; ~4.7M accounts removed in the first month; Meta reports 750k+ by June 2026;
  circumvention concerns [53].
- **South Asia / SE Asia**: Indonesia requires high-risk platforms to deactivate under-16 accounts; Malaysia age
  verification from 1 June 2026; **Bangladesh** has no minimum age, a May 2026 legal notice sought an under-16 ban, and the
  2026 Telecommunication (Amendment) Act mentions technical parental controls and age verification [54]. India's DPDP
  rules (2025) require verifiable parental consent for under-18 data (not re-checked here).
- **Direction of travel**: regulators are blaming *design* (infinite scroll, autoplay), which legitimises tools like
  Reelity and creates press and NGO allies; it also means platforms may ship stronger built-in limits in the EU first.

---

## 4. Bangladesh and South Asia specifics

| Topic | Data | Source and caveat |
|---|---|---|
| Population online | 95.3M internet users (53.4%); 185M mobile connections; 68.3M social media identities (38.3%), 60% male | DataReportal Digital 2027, Oct 2026 [40]. Identities are not unique people. |
| Platform reach (ad audiences) | **TikTok 68.3M adults (57% of 18+, +21.5% YoY)**; Facebook 64.1M (flat); **YouTube 54.3M**; **Instagram 11.0M** | [40]. Ad reach is not MAU. |
| Short video is mostly TikTok, Facebook Reels, YouTube Shorts | Instagram is small in BD; Facebook Lite and TikTok Lite matter on cheap phones | [40], inference. |
| Device brands (web-usage share) | Xiaomi ~17.6%, Samsung ~15.3%, vivo ~10.5%, realme ~9.8%, Oppo ~9.5%, large "Unknown" share (Aug 2026) | StatCounter [41b]. **Tecno/Infinix do not appear**: they may sit in "Unknown" or have lower web share than sales share. ARCHITECTURE says Tecno/Infinix lead *sales*; both views can be true. Test on all six brands. |
| Android versions (Oct 2026) | 16: 25%, 15: 18%, 13: 13%, 14: 11%, 11: 11%, 12: 10% (~88% on 11+) | StatCounter [42]. minSdk 23 is generous; Android 11+ covers most users. |
| Data cost | Roughly BDT 10-25 per GB depending on pack (2025, non-official sources); BDT 16-143/GB range across packs | [55]. An offline app with no data use is a real selling point. |
| Mobile speed | Median mobile download 38.7 Mbps | [40] |
| Paying for apps | Google Play lists cards only for countries like Bangladesh; bKash/Nagad not supported for Play (third-party sources); many debit cards are BDT-only and need international/dual-currency enablement; carrier billing exists (Grameenphone via Fortumo; BTRC raised Robi/Banglalink DOB limits July 2026) but **Play carrier billing in BD is unconfirmed** | [46][56][57]. |
| Local evidence on overuse | Digital addiction 33% among 2,157 university applicants (2024); internet addiction 78% in a 1,168-student sample (2025); harmful TikTok/Facebook use studied among 1,183 adolescents in Kurigram | [58]. Cross-sectional, different scales; no short-video-specific prevalence for BD found. |
| Language | Bangla essential for reach beyond urban English speakers; Scrolless recently added 11 languages (Bangla not confirmed) | [37][44] |
| Local competitors | **No Bangladeshi or Bangla-language reel blocker found.** Closest: an open-source YouTube blocker by a Bangladeshi developer (~5,000 users); Indian YourHour (1M+ installs) added a reel blocker | [44][44b]. |
| Gender | 60-63% of users of each platform are male | [40]. Design and marketing should not assume a female-skewed audience as in US studies. |

---

## Implications for Reelity

### Build (evidence-backed, in priority order)

1. **Keep the friction core and make the exit the hero.** On the block screen the first, biggest button should be
   "Leave" / "Not now" (dismiss had the strongest effect [1]). Keep waits short (~5-10 s); do not rely on messages to do
   the work [1][3]. The typed sentence is fine as an *opt-in* stricter level.
2. **Reel-only blocking that keeps the rest of the app** (DMs, search, long videos) across **Facebook Reels, TikTok,
   YouTube Shorts first** for Bangladesh, Instagram for global users; include Lite apps where signals allow [36][40].
3. **One combined short-video budget across all apps** to blunt substitution [20]; show a single "reels today" number.
4. **Commitment that is hard to undo in the moment, easy to change in advance** (Allcott's limits [4]): weakening a
   setting takes effect tomorrow or after a cooling-off wait; strengthening is instant. Answers HabitLab's drift [18].
5. **"Ask me later" instead of nagging**: when a user weakens a level, offer one reminder in N days to re-strengthen; never
   frequent prompts (they raise attrition [18]).
6. **Gradual escalation inside a session** (each extra reel slightly slower, or the counter more prominent) rather than a
   single pop-up that users learn to ignore [3]; let impulsive users choose an explicit stop.
7. **Anti-"what-the-hell" copy**: no "streak broken"; use "4 of the last 7 days within your limit"; after a lockout or
   blown limit, neutral and kind wording and a fresh start tomorrow [29b].
8. **Track compulsive patterns, not only minutes**: re-opens within 2 minutes, sessions after midnight, longest scroll run
   [14][15]. Offer a **bedtime window** (Instagram's sleep mode is the platform precedent [45b]).
9. **Optional plan at onboarding** ("When I open TikTok after 11 pm, I will ...") - cheap, weak evidence [11].
10. **Optional accountability without a network**: a weekly summary card the user can share through the Android share
    sheet (no INTERNET permission needed) [24].
11. **Reliability as a feature**: per-brand "keep Reelity alive" guides for Xiaomi, Samsung, vivo, realme, Oppo, Tecno,
    Infinix; visible "service stopped" alerts [38].
12. **Bangla first-class**, tiny APK, works offline, no data cost [40][55].

### Avoid

- Claims that Reelity improves mental health, sleep or attention (evidence is small, mixed or correlational [8][9][12][19]).
- Defaulting everyone to the harshest level; hard lockouts as the default (reactance, abandonment [17][18][28]).
- Moralising "brain rot" messages; deliberation messages alone [1].
- Streaks and shame mechanics (the EU DFA proposal even targets streaks as addictive design [51]).
- Anything that looks like parental control or blocks uninstall (Play policy [33]); marketing to children.
- Any SDK that adds INTERNET (including Play Billing v6+ unless proven removable) [48].
- Blocking whole apps by default (users need DMs; drives uninstall) [36].

### How to measure success (on-device, no telemetry)

Primary (computed locally, shown to the user, exportable on request):
- **Reel opens attempted vs completed** and **"Leave" taps at the block screen** (the one sec metric [1]).
- **Reels per day vs the user's own first-week baseline**, at day 14, 30 and **66** (habit horizon [27b][27c]).
- **Days within own limit** (share of last 7 / 30).
- **Settings drift**: share of days at a weaker level than the user first chose [18].
- **Late-night reel minutes** and **quick re-opens**.
- One-tap weekly check-in: "Do you feel more in control this week?" (self-report, stored locally).

Product-level (without breaking privacy):
- Play Console installs, uninstalls and ratings (aggregate, Google-side; no SDK needed); review text themes.
- Closed-test participants share exported JSON or screenshots voluntarily.
- Later: a preregistered study with a university partner where participants opt in to export data, with a control group
  (randomise who gets friction on day 1 vs day 14). Avoid the one sec CoI trap: let the academic partner own the analysis.

Targets to aim for (benchmarks, not promises): 30-50% fewer reel opens by week 6 among active users (one sec reports 57%
[1][CoI]); ~15-20% less time on targeted apps (Allcott [4]); 30-day retention with blocking still on as the north-star
health metric.

### Business model recommendation

**Free and complete core, forever; optional one-time "Supporter" unlock; donations outside the app; grants as a bonus.**
- Core (counting, limits, friction, all three levels, breaks, strikes, dashboard, Bangla) stays free: the evidence says the
  friction itself is what works, and paywalling it would gate the efficacy and kill word of mouth (Opal grew after loosening
  its paywall [26]).
- Supporter unlock (one-time, low local price via Play's Bangladesh minimums [46], ~US$5-10 elsewhere): extras that do not
  gate efficacy (themes, home-screen widgets, extra schedules, advanced charts, export formats). **Only if** Play Billing
  can ship without the INTERNET permission; otherwise skip it on Android and keep the extension/Android free.
- Donations via GitHub Sponsors / website (not linked from inside the Play app) [47]; investigate open-source/privacy
  grants.
- Not subscriptions (BD payment friction, churn, mismatch with a tool meant to make itself less needed) and not parental
  control (policy-blocked).

### Biggest risk

**Platform dependency.** Reelity's core Android value rests on the Accessibility API: one Play policy tightening, Android 17
Advanced Protection revoking it, OEM battery killers, or a YouTube/Facebook redesign that changes view ids can silently
break counting and blocking, while YouTube/Instagram/TikTok's own timers absorb the "simple limit" use case. Mitigations:
multi-signal detection with fast rule updates through app releases, Usage Access fallback, honest "service stopped"
alerts, keep the browser extension strong, and a disclosure and declaration so clean that review is boring.

---

## Sources

Behavioural science
- [1] Grüning, Riedel, Lorenz-Spreen. Directing smartphone use through the self-nudge app one sec. *PNAS* 120(8), 2023.
  doi:10.1073/pnas.2213114120. https://pmc.ncbi.nlm.nih.gov/articles/PMC9974409 (co-author is the app developer)
- [2] Haliburton et al. A Longitudinal In-the-Wild Investigation of Design Frictions to Prevent Smartphone Overuse. CHI 2024.
  https://www.medien.ifi.lmu.de/pubdb/publications/pub/haliburton2024chi/haliburton2024chi.pdf
- [3] Meinhardt, Dragic, Colley, Lukoff, Rukzio. Can't Stop: ... Gradual Interventions for Infinite Scrolling on Short-Form
  Video Platforms. IMWUT 2026. https://arxiv.org/abs/2607.15818
- [4] Allcott, Gentzkow, Song. Digital Addiction. *AER* 112(7), 2022. https://www.aeaweb.org/doi/10.1257/aer.20210867 ;
  https://www.nber.org/papers/w28936
- [5] Hamilton Project / Brookings. Digital addiction: evidence and policy implications, 2026.
  https://www.hamiltonproject.org/publication/paper/digital-addiction-evidence-and-policy-implications/
- [6] Castelo et al. Blocking mobile internet on smartphones improves sustained attention, mental health, and subjective
  well-being. *PNAS Nexus* 4(2) pgaf017, 2025. https://academic.oup.com/pnasnexus/article/4/2/pgaf017/8016017
- [7] Zimmermann & Sobolev. Digital Strategies for Screen Time Reduction: A Randomized Field Experiment. *Cyberpsychol Behav
  Soc Netw* 2023. https://pubmed.ncbi.nlm.nih.gov/36577008/ ; [7b] greyscale review/study, *Mobile Media & Communication*
  2023. https://journals.sagepub.com/doi/10.1177/20501579231212062 ; [7c] Olson et al. 2022, *Int J Ment Health Addict*.
  https://pmc.ncbi.nlm.nih.gov/articles/PMC9112639/
- [8] Burnell et al. The effects of social media restriction: meta-analytic evidence from RCTs. *SSM - Mental Health* 7,
  2025. https://www.rti.org/publication/the-effects-of-social-media-restriction-meta-analytic-evidence-fr
- [9] Social media abstinence meta-analysis, *Scientific Reports* 2025. https://pubmed.ncbi.nlm.nih.gov/40038410/ ;
  [9b] Social media detox meta-analysis of RCTs, 2025. https://www.ncbi.nlm.nih.gov/pmc/articles/PMC11939267/
- [10] Monge Roffarello & De Russis. Achieving Digital Wellbeing Through Digital Self-Control Tools: A Systematic Review and
  Meta-Analysis. *ACM TOCHI* 30(4), 2023. https://iris.polito.it/handle/11583/2972709 ; JMIR review of phone-reduction
  apps 2023. https://www.jmir.org/2023/1/e42541 ; JMIR scoping review 2026. https://www.jmir.org/2026/1/e101150
- [11] Planning a digital detox: RCT to reduce smartphone usage time (preregistered). https://share.swps.edu.pl/handle/swps/1347 ;
  [11b] Wellspent RCT, JMIR mHealth 2026. https://mhealth.jmir.org/2026/1/e56824
- [12] Bradley et al. (Howard lab). Limiting social media use in young adults: four-study replication. *Clinical Psychological
  Science*, 2026 (in press). https://www.psychologicalscience.org/news/2026-aug-young-adults-social-media-well-being.html
- [13] Fitz et al. Batching smartphone notifications can improve well-being. *Computers in Human Behavior* 101, 2019.
  https://scholars.duke.edu/publication/1402953
- [14] Nguyen et al. Feeds, feelings, and focus. *Psychological Bulletin* 151(9), 2025.
  https://ifp.nyu.edu/2025/journal-article-abstracts/bul0000498/ ; [14b] critique: https://reason.com/2025/12/31/study-short-form-video-isnt-rotting-your-brain
- [15] Xiao et al. Addictive Screen Use Trajectories and Suicidal Behaviors ... in US Youths. *JAMA* 334(3), 2025.
  https://pubmed.ncbi.nlm.nih.gov/40531519/
- [16] Orben, Przybylski, Blakemore, Kievit. Windows of developmental sensitivity to social media. *Nat Commun* 13:1649, 2022.
  https://www.cam.ac.uk/research/news/scientists-find-that-the-impact-of-social-media-on-wellbeing-varies-across-adolescence
- [17] Kovacs et al. Rotating Online Behavior Change Interventions Increases Effectiveness But Also Increases Attrition.
  CSCW 2018. https://hci.stanford.edu/publications/2018/habitlab/habitlab-cscw2018.pdf ;
  [17b] Allcott et al. Effects of Facebook and Instagram on the 2020 election (PNAS 2024) and on emotional state (NBER 2025 /
  AEJ: Policy 2026). https://siepr.stanford.edu/publications/working-paper/effect-deactivating-facebook-and-instagram-users-emotional-state
  (run in partnership with Meta)
- [18] Kovacs et al. Not Now, Ask Later: Users Weaken Their Behavior Change Regimen Over Time. CHI 2021.
  https://arxiv.org/abs/2101.11743
- [19] Short-form video and sleep, systematic review (JMIR preprint). https://preprints.jmir.org/preprint/114090 ;
  [19b] Frontiers in Public Health 2025/26. https://public-pages-files-2025.frontiersin.org/journals/public-health/articles/10.3389/fpubh.2025.1644890/pdf
- [20] Aridor. Drivers of digital attention: evidence from a social media experiment (field experiment).
  https://www.tse-fr.eu/sites/default/files/TSE/documents/sem2023/eco_platforms/aridor.pdf ; [20b] BFI working paper
  2026-01. https://bfi.uchicago.edu/wp-content/uploads/2026/01/BFI_WP_2026-01.pdf ; [20c] UK DSIT social media restriction
  pilots, 2026. https://www.gov.uk/government/publications/social-media-restriction-pilots-qualitative-research-with-13-to-17-year-olds-in-the-uk
- [21] Short Video Addiction Scale for middle-school students, *Scientific Reports* 2025.
  https://doaj.org/article/abf544bf6f9e4a41926339b635f737b5
- [22] Short-Video Dependence Scale, *JMIR* 27, 2025. https://www.jmir.org/2025/1/e66341
- [23] Pew Research Center. Teens, Social Media and Mental Health, 22 April 2025.
  https://www.pewresearch.org/internet/2025/04/22/teens-social-media-and-mental-health/
- [24] Ko et al. NUGU: a group-based intervention app. CSCW 2015. https://ic.kaist.ac.kr/files/papers/ko2015nugu.pdf
- [25] Schmidt-Persson et al. Screen media use and mental health of children and adolescents (SCREENS). *JAMA Netw Open* 2024.
  https://pmc.ncbi.nlm.nih.gov/articles/PMC11245724/
- [26b] Goodyear et al. School phone policies and their association with mental wellbeing. *Lancet Reg Health Eur* 2025.
  https://pmc.ncbi.nlm.nih.gov/articles/PMC11850730/
- [27b] Lally et al. How are habits formed. *Eur J Soc Psychol* 2010 (summary). https://bps.org.uk/research-digest/how-form-habit
- [27c] Singh et al. Time to form a habit: systematic review. *Healthcare* 2024 (secondary summary).
  https://www.scientificamerican.com/article/how-long-does-it-really-take-to-form-a-habit/
- [28] Schwartz et al. Lower-risk patterns for digital self-control tools. CHI EA 2021.
  https://unpaywall.org/10.1145%2F3411763.3451843 ; JMIR Formative 2026. https://formative.jmir.org/2026/1/e85349/PDF
- [29b] What-the-hell / abstinence violation effect and self-compassion review. https://pmc.ncbi.nlm.nih.gov/articles/PMC2804396
- Lukoff et al. How the Design of YouTube Influences User Sense of Agency, CHI 2021; SwitchTube, CHI 2023.
  https://par.nsf.gov/servlets/purl/10311866 ; https://faculty.washington.edu/alexisr/switchtube.pdf

User needs
- [34] Apple Discussions, Samsung Community, TechLockdown on bypassing Screen Time / app timers (2023-26).
  https://discussions.apple.com/thread/255275058 ; https://us.community.samsung.com/t5/Galaxy-S23/App-Timer-Bypass-Fix/td-p/3408574
- [35] "Browser fallback loop" developer post. https://dev.to/godnick/the-iphone-app-blocker-rule-for-the-browser-fallback-loop-2n1o
- [36] Feed-only blockers: UNDOOMED https://www.producthunt.com/products/undoomed ; ScrollGuard
  https://www.producthunt.com/p/scrollguard/scrollguard-2 ; Nope https://apps.apple.com/us/app/-/id6768192042
- [37] Android reel blockers: Decafly https://play.google.com/store/apps/details?id=com.decafly.app ; Focsy
  https://play.google.com/store/apps/details?id=com.focsy ; Scrolless https://play.google.com/store/apps/details?id=com.scrolless.app ;
  Scrolln't https://www.producthunt.com/p/scrolln-t/scrolln-t ; DEV post on resource ids
  https://dev.to/astraedus/block-youtube-shorts-and-reels-on-android-keep-the-app-1b9h ; Sane Scrolling
  https://www.androidauthority.com/sane-scrolling-app-block-shorts-videos-3504155
- [38] AppBlock help: accessibility turned off by OEMs. https://appblock.app/why-do-some-device-manufacturers-break-accessibility-or-background-blocking/ ;
  SKEDit / Maxymo help pages. https://maxymo.zendesk.com/hc/en-us/articles/360061430114-Accessibility-service-keeps-shutting-off
- [39] Opal community forum ($132 renewal, update bugs). https://community.opal.so/t/132-re-subscription-it-s-time-to-say-goodbye/2898 ;
  https://www.onclarity.com/leaderboard/insight/opal

Market and policy
- [26] RevenueCat, Opal: freemium to 1M DAU, $5M -> $10M ARR, 29 Apr 2026.
  https://www.revenuecat.com/blog/growth/kenneth-schlenker-sub-club-podcast-2026 ; [26c] Opal raises $10M (date unverified).
  https://runtimewire.com/article/opal-raises-10m-unveils-new-opal-attention-os-kenneth-schlenker ; TechCrunch seed 2021.
  https://techcrunch.com/2021/01/26/opal-raises-4-3-million-for-its-digital-wellbeing-assistant-for-iphone/embed/
- [27] RevenueCat, one sec / Frederik Riedel, 15 Apr 2026. https://www.revenuecat.com/blog/growth/frederik-riedel-expected-12-his-app-cut-screen-time-by-57 ;
  [27d] one sec App Store pricing https://apps.apple.com/app/id1532875441 ; Android in-app distractions
  https://tutorials.one-sec.app/en/articles/4071170
- [29] Entrepreneur on Brick, May 2026. https://www.entrepreneur.com/business-news/these-founders-built-a-device-that-solves-phone-addiction
- [30] Fortune on Bloom, Brick and Gen Z analog trend, 13 Feb 2026.
  https://fortune.com/2026/02/13/analog-gen-z-phone-addiction-bloom-brick-app-blockers-dumb-phones-social-media/
- [31] ScreenZen. https://www.screenzen.co/ ; https://apps.apple.com/app/id1541027222
- [32] Clearspace (YC). https://ycombinator.com/companies/clearspace ; https://www.vcbacked.co/company/clearspace
- [33] Google Play: Use of the AccessibilityService API. https://support.google.com/googleplay/android-developer/answer/10964491
- [40] DataReportal, Digital 2027: Bangladesh (Oct 2026 data, published 5 Nov 2026). https://datareportal.com/reports/digital-2027-bangladesh
- [41] Market-size reports (illustrating disagreement): MarketsandMarkets https://www.marketsandmarkets.com/Market-Reports/mental-health-apps-market-179040407.html ;
  Technavio https://www.technavio.com/report/mental-health-apps-market-analysis
- [41b] StatCounter, mobile vendor share Bangladesh 2026. https://gs.statcounter.com/vendor-market-share/mobile/bangladesh
- [42] StatCounter, Android version share Bangladesh, Oct 2026. https://gs.statcounter.com/os-version-market-share/android/mobile-tablet/bangladesh
- [43] Life360 acquires ZenScreen (2019). https://www.life360.com/press/life360-acquires-leading-screen-time-app-zenscreen-unveils-enhanced-benefits ;
  Screen Time Labs (2016). https://www.setsquared.co.uk/screen-time-labs-acquired-by-awareness-technologies/
- [44] YourHour (Mindefy). https://www.similarweb.com/app/google/com.mindefy.phoneaddiction.mobilepe ; [44b] Bangladeshi
  developer's open-source YouTube blocker. https://www.producthunt.com/p/undefined/hi-i-m-dipto-i-built-an-open-source-youtube-blocker-used-by-5-000-people
- [45a] YouTube Shorts timer, Oct 2025. https://techcrunch.com/2025/10/22/youtube-adds-at-timer-for-you-to-stop-scrolling-shorts ;
  https://www.androidauthority.com/youtube-shorts-time-limits-3609271/
- [45b] Instagram Teen Accounts. https://about.instagram.com/community/teen-accounts ; https://familycenter.meta.com/instagram-safety/
- [45c] TikTok time and wellbeing, Nov 2025. https://newsroom.tiktok.com/news-time-and-wellbeing ;
  https://techcrunch.com/2025/11/18/tiktok-will-now-give-you-badges-for-limiting-your-doomscrolling
- [46] Android Developers Blog: sub-dollar pricing incl. Bangladesh, March 2021.
  https://android-developers.googleblog.com/2021/03/sub-dollar-pricing-expansion-in-20.html ; Google Play payment methods
  https://support.google.com/googleplay/answer/2651410
- [47] Google Play Payments policy. https://support.google.com/googleplay/android-developer/answer/9858738
- [48] Play Billing Library adds INTERNET from v6 (developer reports) https://lr.eu.psf.lt/r/androiddev/comments/1e4ctxd/psa_play_billing_library_v6_silently_adds_the/ ;
  Play SDK index https://play.google.com/sdks/details/com-android-billingclient-billing
- [49] Apple Screen Time API docs and forums. https://developer.apple.com/documentation/familycontrols ;
  https://developer.apple.com/forums/thread/716531
- [50] European Commission, preliminary finding on TikTok's addictive design, 6 Feb 2026.
  https://digital-strategy.ec.europa.eu/en/news/commission-preliminarily-finds-tiktoks-addictive-design-breach-digital-services-act
- [51] Digital Fairness Act proposal coverage, Nov 2026. https://www.ghacks.net/2026/11/11/eu-proposes-digital-fairness-act-to-ban-dark-patterns-and-let-users-turn-off-streaks-and-autoplay/ ;
  https://www.osborneclarke.com/insights/proposed-eu-digital-fairness-act-targets-addictive-design-dark-patterns-and-unfair ;
  EP briefing on addictive design, May 2026 https://epthinktank.eu/2026/05/06/addictive-design-on-online-platforms/
- [52] Virginia SB 854 in force Jan 2026. https://www.route-fifty.com/digital-government/2026/01/virginia-social-media-law-takes-effect-amid-legal-challenge/410642 ;
  https://law.lis.virginia.gov/vacode/59.1-577.1/
- [53] Australia under-16 ban results. https://www.pbs.org/newshour/world/social-media-platforms-removed-4-7-million-accounts-after-australia-banned-them-for-children-younger-than-16 ;
  https://about.fb.com/news/2026/08/metas-compliance-with-australias-social-media-ban/
- [54] Bangladesh debate: Daily Star, Can a social media ban for children work in Bangladesh? (2026)
  https://asianews.network/can-a-social-media-ban-for-children-work-in-bangladesh/ ; Dhaka Tribune legal notice
  https://www.dhakatribune.com/bangladesh/court/409584/legal-notice-seeks-ban-on-social-media-use-for ; Biometric Update, May
  2026 https://www.biometricupdate.com/202605/age-assurance-debate-arrives-in-bangladesh
- [55] Data prices: Future Startup, Sept 2025 https://futurestartup.com/2025/09/11/how-complexity-became-telecos-most-profitable-product/ ;
  Bonik Barta https://bonikbarta.net/home/news_description/398017/Cost-per-gigabyte-averages-at-BDT-4-sold-for-BDT-25-35
- [56] Carrier billing in Bangladesh: Grameenphone + Fortumo https://thefastmode.com/technology-solutions/18711-grameenphone-fortumo-launch-direct-carrier-billing-in-bangladesh ;
  Dhaka Tribune on DOB limits https://www.dhakatribune.com/amp/business/422889/mobile-billing-expands-digital-payment-options-for
- [57] Card limits for app payments in Bangladesh (third-party) https://www.nsave.com/article/dual-currency-card-limits-bangladesh
- [58] Bangladesh studies: digital addiction among university applicants (2024) https://www.ncbi.nlm.nih.gov/pmc/articles/PMC11044373/ ;
  internet addiction among university students (BMC Psychiatry 2024) https://link.springer.com/article/10.1186/s12888-024-05737-9 ;
  BSMMU Journal 2025 https://doaj.org/article/496722a6bc0b49299af3e47de132e6db

### Gaps and things not verified

- Exact Allcott et al. AER figures (working-paper numbers used); Monge Roffarello pooled effect size (paper not reachable).
- Whether Play Billing works with INTERNET removed; whether Google Play carrier billing is live in Bangladesh.
- Opal's $10M round date; Brick revenue; one sec revenue (all company or third-party claims).
- Tecno/Infinix share in Bangladesh (StatCounter does not list them).
- No independent evaluation exists of YouTube, Instagram or TikTok time tools.
