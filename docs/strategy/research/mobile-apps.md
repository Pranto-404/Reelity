# Mobile competitor research: short-video counters, blockers and screen-time apps

_Research date: 29 November 2026. Sources: public store listings (Google Play via AppGoblin mirrors, Apple App Store), developer sites, help centres, Product Hunt, F-Droid, press reviews and review-aggregator blogs. Nothing was installed or reverse-engineered beyond public information._

## 1. Introduction

The market has split into three groups:

1. **Short-video specialists** (mostly Android, mostly launched 2024-2026): ScrollGuard, Scrolless, Focsy, Decafly, ReelCounter, Thumbo, DoomLock (formerly NoScroll), Unscroll, Zero Scroll, Reel Killer, Scrolln't, AwayDoomscrollin', plus iOS web-wrapper apps such as StopScroll, UNDOOMED and Scrolless for iOS. Almost all of them use the Android **AccessibilityService** to find the Reels/Shorts screen and leave the rest of the app working. Most have small install bases. ScrollGuard (about 224K installs) is the largest.
2. **General screen-time and blocking apps** that added a Reels/Shorts toggle: AppBlock, one sec, YourHour, Stay Focused and minimalist phone. Others still block only whole apps: Opal, ScreenZen, Clearspace, Jomo, Brick, Freedom, StayFree, ActionDash, Lock Me Out, Forest and BlockSite.
3. **Platform owners**: Google Digital Wellbeing (Android 17 "Pause Point"), Apple Screen Time, and, importantly, **YouTube's own Shorts daily limit** (Oct 2025), which can be set to 0 minutes to remove the Shorts feed.

**iOS limitation (important):** Apple's Screen Time / Family Controls API can only block **whole apps or websites**. It cannot remove the Reels tab inside the Instagram app. one sec says so directly in its help centre ("no way technically to build such a feature on iOS"). iOS short-video blockers therefore either (a) open the social site in their own browser and filter it (StopScroll, UNDOOMED), or (b) ship a Safari extension (ScrollGuard iOS, Scrolless iOS). Users complain that this does not cover the native apps.

**How to read the data:** Install and rating figures for Android come from AppGoblin's mirror of Google Play (late Nov 2026). They are estimates. Play Store pages did not render directly for our fetch tool. Privacy statements are the developer's own claims unless an SDK scan is cited. Anything marked "(unverified)" or "?" is uncertain.

---

## 2. Feature matrix

Legend: **✓** = offered · **✗** = not offered or not found in any public material · **partial** = limited or only on one platform or tier · **?** = sources conflict or are unclear.
The Reelity column reflects the product brief (extension released, Android in development). It is included for comparison and is not an external claim.

### 2a. Short-video specialists

| Group | Feature | Reelity | ScrollGuard | Scrolless (Android) | Focsy | Decafly | ReelCounter | Thumbo | DoomLock (ex-NoScroll) | Unscroll | Zero Scroll | Reel Killer | Scrolln't | AwayDoomscrollin' | StopScroll (iOS) | UNDOOMED (iOS) |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Tracking | Counts individual short videos | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | partial (counts blocks) | ✗ | ✗ | ✗ | partial (counts interventions) | ✗ | ✗ |
| Tracking | Time spent in short-video feeds specifically | ✓ | partial | ✓ | ? | partial | ? | ✗ | ✓ (active-scroll time) | ? | ? | ✗ | partial | partial ("curtain time") | ✓ | ✓ |
| Tracking | Whole-app screen-time stats | ✗ | ✓ | ✗ | ✓ | ✓ | ✓ (per app) | ✗ | ? | ✗ | ? | ✗ | ✓ | ✗ | ✗ | ✓ |
| Tracking | Live on-screen counter / overlay | ? | ✗ | ✗ | ✗ | ✗ | ✓ (floating) | ✓ (live) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Tracking | History and charts (day/week) | ✓ | ✓ | ✓ | ✓ | ✓ (7 days) | ✓ | ✓ | ? | ✓ | ? | ? | ✓ | ✓ (day/week/month, busiest hour) | ✓ | ✓ |
| Limits | Daily limit by **number** of videos | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Limits | Daily **time** limit on the short-video feed | ✓ | ✓ | ✓ | partial | ✓ | ? | ✗ | ✓ | ✓ | ? | ✓ | ✓ | ✗ (by design) | ✓ | ✓ |
| Limits | Whole-app time limits | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | partial | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ (in its browser) |
| Limits | Open/launch-count limits | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Limits | Session/interval caps or cooldowns | partial | ✓ (anti-scroll popup) | ✓ (Interval Timer) | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✓ (hourly caps) |
| Blocking | Blocks only the short-video section (rest of app works) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial (pause at limit) | partial | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (own browser) | ✓ (own browser) |
| Blocking | Blocks the whole app | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ | ✓ ("Nuke mode") | ? | ✗ | ✗ | ✗ |
| Blocking | Blocks short video in browsers/websites | ✓ (extension) | partial (iOS Safari) | ✗ | ✓ | ✓ (reads URL bar) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ |
| Blocking | Per-platform on/off toggles | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ? | ✓ | ✓ | ✓ | ✓ | ✓ |
| Blocking | Covers 5 or more platforms (adds Snapchat/X/Reddit) | partial (4) | ✓ | ✓ | partial (3) | partial (2) | partial (4) | ✓ | ✓ | ✓ | ? | ✓ | partial (2) | partial (3) | ✓ | ✓ (7) |
| Blocking | Blocks other feeds (Explore, Stories, Search, comments, home) | ✗ | ✓ | partial | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✓ |
| Blocking | Exception for a reel sent in DMs or opened on purpose | ? | ? | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ ("watch one Reel you open") | ✗ | partial |
| Friction | Wait / countdown before access | ✓ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Friction | Wait that grows with each open | partial (levels/strikes) | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Friction | Breathing exercise | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Typing / math / thinking challenge to unlock | ✓ (type a sentence) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (math) | ✗ | ✗ | ✗ |
| Friction | Physical task or hardware key | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Limited pauses/breaks | ✓ (5-min break) | ✓ ("limited pausing") | ✓ (Pause mode) | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (2/5/10 min) | ✗ | ✗ | ✗ | ✗ | ✓ (Break mode) | ✗ |
| Friction | Gentle nudge popup while scrolling | ✓ | ✓ | ✗ | ✗ | ✗ | ✓ (goal alerts) | ✓ (mascot) | ? | ✗ | ✗ | ✗ | ✓ ("roast") | ✗ | ✗ | ✗ |
| Intentionality | Intention prompt ("why are you here?") | partial (the typed sentence) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Intentionality | Redirect to a healthier part of the app (e.g. DMs) | ✗ | ✗ | ✗ | ✗ | ✓ (taps Messages) | ✗ | ✗ | ✗ | ✗ | ✗ | partial (auto-scrolls past reels) | ✗ | ✓ (opens Messages) | ✗ | ✓ ("Messages Only") |
| Intentionality | Custom messages / quotes | ? | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Social | Accountability partner / friend approval / friend holds PIN | ✗ | ✓ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial (Parent Lock) |
| Social | Friends leaderboard / competition | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ ("battle") | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Gamification | Streaks | ? | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ (by design) | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ |
| Gamification | Score / mascot / virtual reward | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (mascot) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (Clarity Score) |
| Insights/AI | Weekly report / recap | ? | ? | ✗ | ✗ | ✗ | partial | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✓ |
| Insights/AI | AI features | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Insights/AI | Data export (CSV/PDF) | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Scheduling | Schedules (time-of-day rules) | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✓ (quiet hours) | ✗ | ✓ | ✗ | ✓ (blackout window) | ✗ | ✗ | ✗ | ✗ |
| Scheduling | Focus / Pomodoro timer | ✓ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Scheduling | Location / Wi-Fi triggers | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | Strict mode (settings locked during a block) | ✓ (3 levels) | ✓ | ✗ | ✓ | ✓ (Pro) | ✗ | ✗ | ? | partial (PIN) | ✗ | ✗ | ✓ ("Hardcore") | ✗ | ✗ | partial |
| Anti-tamper | Uninstall protection (Device Admin) | ✗ | ✓ (optional) | ✗ | ✗ | ✗ (explicitly not) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | Penalty for repeated overrides (strikes lead to lockout) | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial ("forfeit") | ✗ | ✗ | ✗ |
| Anti-tamper | Delay before weaker settings take effect | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | PIN/password on settings | ? | ✓ | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ |
| Anti-tamper | Alerts and OEM fixes when the background service is killed | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✓ (Xiaomi autostart) | n/a | n/a |
| Privacy | No account needed | ✓ | ✓ | ✓ | ? | ✓ | ✓ | ✓ | ✓ | ✓ | ? | ✓ | ✓ (sync optional) | ✓ | ✓ | ✓ |
| Privacy | No third-party analytics/trackers | ✓ | ✗ (Firebase, Mixpanel) | ✓ | ? | ✓ (claimed) | partial (opt-out stats) | ✓ (claimed) | ✓ | ✓ (claimed) | ✗ (ads) | ✓ (claimed) | ✓ (claimed) | partial (opt-in) | ✓ (label) | partial (opt-in) |
| Privacy | No INTERNET permission / fully offline | ✓ | ✗ | ? | ? | ? | ✗ | ? | ✓ | ? | ✗ | partial (claims offline) | ✗ | ✗ | ✗ | ✗ |
| Privacy | Open source | ✓ (MIT) | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (GPL-3) | ✗ | ✗ |
| Platform | Android | ✓ (in dev) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (likely) | ✓ | ✓ (F-Droid) | ✗ | ✗ |
| Platform | iOS | ✗ | ✓ | ✗ (different iOS app shares the name) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ |
| Platform | Desktop browser extension | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Platform | Android Accessibility detection | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | n/a | n/a |
| Platform | iOS Screen Time API | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Platform | Web wrapper or Safari extension | ✗ | ✓ (iOS) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ |
| Platform | Home-screen widget | ? | ✓ (iOS) | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ |
| Pricing | Free core | ✓ (all free) | ✓ | ✓ (fully free) | ✓ | ✓ | ✓ (2 apps) | ✓ (fully free) | ✓ | ✓ | ✓ | ✗ (paid once) | ✓ (fully free) | ✓ (fully free) | ✓ | ✓ |
| Pricing | Subscription | ✗ | ✓ (~$1-2/mo) | ✗ | ✓? | partial (Pro) | ✓? | ✗ | partial (Pro) | partial (premium) | partial | ✗ | ✗ | ✗ | ✓ ($7.99/$29.99) | ✓ ($1.99-2.99/mo) |
| Pricing | One-time / lifetime option | n/a | ? | n/a | ? | ? | ? | n/a | ? | ? | ? | ✓ | n/a | n/a | ✗ | ✓ ($29.99) |
| Pricing | Shows ads | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✓ (free tier) | ✗ |

### 2b. General screen-time and blocking apps, plus platform tools

| Group | Feature | AppBlock | one sec | Opal | ScreenZen | Clearspace | Jomo | Brick | Freedom | StayFree | ActionDash | Digital Wellbeing | Apple Screen Time | YourHour | Stay Focused | Lock Me Out | Forest | BlockSite | minimalist phone | Olauncher | YouTube (native) |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Tracking | Counts individual short videos | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Tracking | Time in short-video feeds specifically | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (Shorts only) |
| Tracking | Whole-app screen-time stats | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial | partial | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial | partial | ✓ | ✓ | ✗ | partial |
| Tracking | Live on-screen counter / overlay | ✗ | ✗ | ✓ (Live Activity) | ✗ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✓ (floating timer) | ✗ | ✗ | ✗ | ✗ | partial (progress bar) | ✗ | ✗ |
| Tracking | History and charts | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial | ✓ | ✓ | ✓ | ✗ | ✓ |
| Limits | Daily limit by number of videos | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Limits | Daily time limit on the short-video feed | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (0-120 min) |
| Limits | Whole-app time limits | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | partial | ✓ | ✗ | ✗ |
| Limits | Open-count limits | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✗ |
| Limits | Session caps / cooldowns | ✗ | partial | partial | ✓ | ✓ | partial | ✗ | ✗ | ✗ | ✗ | partial (Pause Point timer) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Blocking | Blocks only the short-video section | ✓ (Android) | ✓ (Android) | ✗ | ? | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✓ | ✗ | ✓ (0-min limit removes Shorts) |
| Blocking | Blocks the whole app | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (pause) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial (hide) | ✗ |
| Blocking | Blocks websites | ✓ | ✓ | ✓ | ✓ | ? | ✓ | ? | ✓ | ✓ | ✓ | partial | ✓ | ? | ✓ | ✓ | ✗ | ✓ | ✓ | ✗ | ✗ |
| Blocking | Per-platform short-video toggles | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✓ | ✗ | n/a |
| Blocking | Covers 5 or more short-video platforms | partial | partial | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial (3) | partial (3) | ✗ | ✗ | ✗ | partial (4) | ✗ | n/a |
| Blocking | Blocks other feeds (Stories, Spotlight, Status) | ✓ | partial | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Blocking | DM/deliberate-reel exception | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Wait / countdown before access | ? | ✓ | ✓ (Waiting Room) | ✓ | ✓ | ✓ (5 s) | ✗ | ✗ | ✗ | ✗ | ✓ (Android 17, 10 s) | ✗ | ✓ (Mindful Pause) | ✗ | ✗ | ✗ | ✗ | partial | ✗ | ✗ |
| Friction | Wait that grows with each open | ✗ | partial | ✓ (adjustable "Resistance") | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Breathing exercise | ✗ | ✓ | ✗ | partial (Halo) | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✓ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ |
| Friction | Typing / thinking task to unlock | ✗ | ✗ | ✗ | ✓ (extra task) | ✗ | partial (exercise) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Physical task or hardware key | ✗ | ✗ | ✗ | ✓ (Halo, $49) | ✓ (push-ups on camera) | ✓ (NFC tags) | ✓ (NFC puck, $59) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Limited pauses/breaks | partial | ✗ | ✓ | ✓ (limited unlocks) | ✓ (allowances) | ✓ | ✓ (emergency unbricks) | ✗ | ✗ | ✗ | ✓ ("Take a break") | ✓ ("One more minute") | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Friction | Nudge after N minutes | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (overuse reminders) | ✗ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✓ (reminders) | ✗ | ✓ (dismissible for adults) |
| Intentionality | Intention prompt | ✗ | ✓ | partial | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Intentionality | Redirect / suggested alternatives | ✗ | partial | ✗ | ✓ (checklist) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (photos, audiobook) | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (redirect mode) | ✗ | ✗ | ✗ |
| Intentionality | Custom messages / quotes | ✗ | ✗ | ✓ | ✓ | ✓ (quotes) | ✓ (tips) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Social | Accountability partner | ✗ | ✗ | ✗ | ✓ (friends) | ✓ | partial (family) | ✗ | ✗ | ✗ | ✗ | ✗ | partial (Family Sharing) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial (supervised) |
| Social | Leaderboard / competition | ✗ | ✗ | ✓ | ✗ | partial (challenges) | ✓ (squads) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ |
| Gamification | Streaks | ✗ | ✗ | partial | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✗ | ✗ | ✗ | ✗ |
| Gamification | Score / virtual reward | ✗ | ✗ | ✓ (Focus Score, gems) | ✗ | partial | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (trees, coins, real trees) | ✗ | ✗ | ✗ | ✗ |
| Insights/AI | Weekly report | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ |
| Insights/AI | AI features | ✗ | ✗ | partial ("Autofocus" planned) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Insights/AI | Data export | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (CSV) | ✗ | ✗ | ✗ | ✓ (PDF/XLSX) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Scheduling | Schedules | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (Downtime) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ |
| Scheduling | Focus / Pomodoro timer | partial | ✓ | ✓ | partial | partial | partial | partial | ✓ | ✓ | ✓ | ✓ | partial | partial | ✓ | partial | ✓ | ✓ | ✓ | ✗ | ✗ |
| Scheduling | Location / Wi-Fi triggers | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | partial (Brick Night, Bluetooth) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | Strict mode | ✓ | partial | ✓ (Deep Focus) | ✓ | ✓ | ✓ (N days) | ✓ | ✓ (Locked Mode) | partial | ✗ | ✗ | partial (passcode) | ✓ | ✓ | ✓ | partial | ✓ | partial | ✗ | partial (teens only) |
| Anti-tamper | Uninstall protection | ✓ | ✗ | partial | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | n/a | ? | ✓ | ✓ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Anti-tamper | Penalty for repeated overrides | ✗ | ✗ | ✗ | partial (limited unlocks) | ✗ | ✗ | partial (finite unbricks) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | Delay before weaker settings take effect | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial (restart to disable Pause Point) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Anti-tamper | PIN/password on settings | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✗ | ? | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✗ | ✗ |
| Anti-tamper | Watchdog when service is killed | ? | ? | ? | ? | n/a | n/a | ? | partial (Device Admin) | ? | ? | n/a | n/a | ? | ? | ? | ? | ? | ? | n/a | n/a |
| Privacy | No account needed | partial | ✓ | ✗ | ✓ (core) | ✗ | ✗ | ? | ✗ | partial | ✓ | partial | partial | ✓ | ✓ | ✓ | partial | partial | ✓ | ✓ | ✗ |
| Privacy | No third-party analytics/trackers | ✗ (AppsFlyer, Singular, FB SDK) | ✗ (Firebase, Sentry) | ✗ (tracking identifiers) | ✗ (Firebase, Smartlook) | ✗ (tracking) | ✗ | ? | ✗ (Kochava, Braze) | ✗ (Amplitude, Singular) | ? | ✗ | partial | ✗ (ad SDKs) | ✗ | ✓ (mostly) | ✗ (7 ad networks) | ✗ | ✗ (Branch, Mixpanel) | ✓ | ✗ |
| Privacy | No INTERNET / fully offline | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | partial | ✗ |
| Privacy | Open source | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ (GPL-3) | ✗ |
| Platform | Android | ✓ | ✓ | ✓ (unverified details) | ✓ | ? | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ |
| Platform | iOS | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ? | ✗ | ✗ | ✓ | ✗ | ✗ | ✗ | ✓ | ✓ | ? | ✗ | ✓ |
| Platform | Desktop / browser | ✓ | ✓ | partial | ✓ | ✗ | ✓ (Mac) | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ (Mac) | partial (Android TV) | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ |
| Platform | Android Accessibility detection | ✓ | ✓ | ✓ (reported) | ✓ | ? | n/a | ? | ✓ | ? | ✓ | n/a (system) | n/a | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | partial (optional) | n/a |
| Platform | iOS Screen Time API | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ? | n/a | n/a | (is the API) | n/a | n/a | n/a | ✓ | ✓ | ? | n/a | n/a |
| Platform | Web wrapper / Safari | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ |
| Platform | Widget | ? | ? | ✓ | ? | ? | ? | ? | ? | ✓ | ? | ✓ | ✓ | ? | ? | ? | ✓ | ? | ? | ✗ | ✗ |
| Pricing | Free core | ✓ | ✓ (1 app) | ✓ (1 rule) | ✓ (all free) | ✓ (1 app) | ✓ | ✗ (hardware) | ✓ (2-h sessions) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ (Android) | ✓ (5 apps) | ✓ | ✓ | ✓ |
| Pricing | Subscription | ✓ | ✓ (~$19.99/yr) | ✓ ($99.99/yr, $19.99/mo) | ✗ (tips $5-40) | ✓ ($44.99-49.99/yr) | ✓ ($29.99/yr) | ✗? | ✓ ($39.99/yr) | ? | ✗ | ✗ | ✗ | ✓ | ✓ | partial | partial (Forest Plus) | ✓ | ✓ | ✗ | ✗ |
| Pricing | One-time / lifetime | ? | ? | ✓ ($399) | n/a | ✗ | ✓ ($99.99) | ✓ ($59 puck) | ? | ✗ | ✗ | n/a | n/a | ? | ? | ? | ✓ (iOS $3.99) | ? | ? | n/a | n/a |
| Pricing | Shows ads | ✗ (but ad SDKs found) | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✗ | ✓ (Android) | ✓ | ✗ | ✗ | n/a |

---

## 3. Per-product profiles

### Short-video specialists

**ScrollGuard ("Hide Reels Shorts"), BreakTheScroll (US/Estonia)**
- Platforms: Android (com.luderapp.scrollguard, first release Jan 2024) and iOS (Safari extension plus in-app browser, launched about Feb 2026).
- Scale: about 224K Android installs; 4.73★ from 4.1K ratings (Android); 4.2★ from 159 ratings (iOS).
- Business: freemium. AlternativeTo lists about $1-2/month. iOS IAP tiers are $3.99, $19.99, $29.99 and $59.99. No ads.
- Detection: AccessibilityService detects swipe gestures and short-video screens. Device Admin is used only for the optional "prevent uninstall".
- Core: hides Reels/Shorts on Instagram, Facebook, YouTube, Snapchat, Reddit and TikTok while keeping DMs. Shows usage stats.
- Clever: "Anti-Scroll Mode" watches **any app** and pops up after long scrolling with "pause 1 minute or quit". It also offers custom break messages, limited pauses, and a password Strict Mode meant to be handed to an accountability partner.
- Privacy: claims "data stays on device", but the SDK scan shows **Firebase and Mixpanel analytics** and RevenueCat. The iOS label lists Product Interaction data for analytics.
- Praise (iOS reviews): reel blocking works; Instagram time drops to 30-60 min a day; removes Instagram ads.
- Complaints (iOS): Safari-only, so the native apps are not covered; paywalled filters; upload errors and a sluggish UI in its browser.

**Scrolless (Android), Duarte Barbosa (Portugal)**
- Android only. First release Dec 2025. 4.84★ from 310 ratings, about 7.5K installs. The iOS "Scrolless: Feed Blocker" is a separate product by Floersch Engineering.
- Business: completely free, no IAP, no ads. **Open source** (github.com/DuarteBarbosaDev/Scrolless).
- Detection: Accessibility, used only to spot supported short-video screens. It states it does not "record, store or send your screen content".
- Core: covers TikTok, Instagram Reels, YouTube Shorts, Facebook Reels and Snapchat. Four modes: Block All, Daily Limit, **Interval Timer** and Pause.
- Clever: **allow videos sent in DMs**; an option to count Stories toward the limit; usage history kept on the device.
- Privacy: no account, no analytics, no tracking. This is the closest privacy match to Reelity.
- Reviews: high average but few written reviews were visible. No complaint themes found (small sample).

**Focsy, "consistency solutions" (Poland)**
- Android. Released Mar 2026. Small: about 429 installs, no ratings yet. Freemium IAP, no ads.
- Accessibility detects Reels/Shorts/FB Reels and other chosen screens.
- Core: section blocking plus whole-app and website blocking, daily app limits, scheduled focus windows and daily stats.
- Clever: can also block **YouTube search and comments** and, optionally, Instagram DMs. Strict mode locks rules for the session. **Friend approval** is needed to change limits.
- Privacy: says the Accessibility service is used only for blocking. No Data Safety detail was found and no SDK scan exists.
- Reviews: none yet.

**Decafly, Tran Ngoc Nam (Vietnam)**
- Android. Released Sep 2026. About 823 installs, no ratings. Free with a Pro IAP. No ads, no account.
- Detection: Accessibility identifies the open app **and the screen inside it** (Shorts player, Reels tab). It also reads the **address bar of supported browsers** while on Shorts/Reels pages, and says it never does so while the user is typing.
- Core: per-section setting of Block, Daily limit or Off, for Shorts, Reels, **Explore and Stories**. Also whole-app blocking, schedules, a widget and 7-day history.
- Clever: a **breathing countdown whose wait grows with every open**, and an option that auto-taps Instagram's **Messages tab** when Instagram opens on the home feed. It is unusually candid: it lists what it does not do (no ad-blocking, no uninstall prevention).
- Pro: strict mode, more schedules, per-app limits, insights.
- Privacy: says nothing on screen or in the address bar is stored or sent. Not SDK-scanned yet.

**ReelCounter: Block Reels, ReelCounter (Romania), com.reelcounter.app**
- Android. Released Oct 2025. About 17K installs; the rating display is inconsistent (4.6★ shown, "no ratings" also shown).
- Business: free with IAP. Free users can block in 2 apps; Pro covers all 4 (IG, YT, TikTok, FB). No ads.
- Detection: Accessibility. It **tells videos apart by reading author and caption** on screen and says this is processed on device and not saved.
- Core: counts every reel, Short and TikTok; daily goals and notifications; **streaks**; per-app stats; **floating on-screen counter**; home-screen widget.
- Privacy: sends **anonymous usage statistics, crash reports and purchase checks**. Users can switch the usage stats off.
- Note: a second, unrelated app, "ReelCounter – Limit Reels" (BodyIQLabs, com.reelscounter.app, about 1.4K installs, **ads plus IAP**), has count-based limits, a "daily goal mode" that blocks apps until a goal is met, a countdown before social apps and a calendar view. It claims no internet is needed, but ads imply network use.

**Thumbo: Reel Counter & Limit, Zone Optimize LLC (US)**
- Android. Launched 24 Oct 2026. Tiny install base. Free, no IAP, no ads.
- Accessibility, "limited to spotting a new Reel or Short" in 5 apps (IG, YT, TikTok, Snapchat, FB).
- Core: a **live count overlaid on top of the reels**; daily limits overall and per app that pause you at the limit; quiet hours; weekly stats and streaks.
- Clever: a **mascot that reacts to your scrolling**, and an optional **friend "battle" where the lower count wins**.
- Privacy: claims no reading of messages, posts or typed text, and counts stay on the device.

**DoomLock (formerly NoScroll), dev.noscroll.app**
- Android. Renamed from NoScroll; the listing says "NoScroll is now DoomLock". Free with Pro IAP.
- Detection: Accessibility that detects **active scrolling** rather than app-open time, "tuned per app" for short-video feeds versus text feeds.
- Privacy: the listing says there is **no INTERNET permission** and declares no data collected or shared. This is the same privacy pitch as Reelity.
- Positioning: deliberately **no streaks, gamification or guilt**.
- Ratings, installs and reviews: not retrievable (the Play page did not render and there is no AppGoblin entry). Treat the details as unverified.

**Unscroll, PYRBIT (package com.stopscroll.app, so likely the Android "StopScroll")**
- Android. Free with premium features (prices not published). Uses accessibility permission.
- Core: blocks Shorts/Reels on YouTube, Instagram, Facebook, TikTok, Snapchat and X. Daily scroll limits with presets (30/45/60 min). **Pause blocking for 2, 5 or 10 minutes.** 4-digit PIN. Block counts per app. Schedules. Themes and reminders.
- Privacy: says all data stays on the device and nothing is tracked or sold.
- Ratings and reviews: not found. The product page is on GitHub Pages, not the developer's own domain.

**Zero Scroll: Block Short Reels, Devsig Technologies (India)**
- Android. Released Aug 2024. About 1.1K installs, no ratings. **Ad-supported plus IAP.**
- Accessibility-based blocking of reels/shorts that can be toggled in Accessibility settings. Little else is documented.
- Note: shows the low-effort, ad-funded end of the market, and shows that Indian-subcontinent developers are already targeting this need.

**Reel Killer, maker "Ren Ato" (Product Hunt)**
- Platform not named; it uses "an accessibility API to read the screen", so it is very likely Android. **One-time purchase**: no ads, no subscription, no IAP.
- Default mode: full-screen videos **push you out**, and in mixed feeds videos are **scrolled past automatically**. "Nuke mode" blocks the whole app.
- Per-app daily allowance and a scheduled "blackout window". Supports Facebook, Reddit, X, Instagram, YouTube and TikTok, but not browsers yet.
- Privacy: offline, no data, no tracking. No reviews (0 on Product Hunt).

**Scrolln't (Product Hunt, Android, solo maker)**
- Free, no ads, with optional backend sync. Blocks Instagram Reels and YouTube Shorts while keeping DMs and long-form video.
- Friction: **progressive delays**, **math verification to forfeit** a block, "Hardcore Mode", and a sarcastic **"roast" engine**. Also focus history, streaks, app limits and **friends leaderboards**.
- Technical note from the maker: matches on **text and content-description labels ("Reels", "Shorts") instead of resource IDs**, because Meta changes IDs often. Also warns that **Xiaomi and Samsung battery managers kill the service**.
- Claims that Opal, Forest, Freedom and StayFree are "all-or-nothing" package blockers. This is a competitor claim.

**AwayDoomscrollin', Resolve Community (F-Droid)**
- Android, GPL-3.0, free. v1.5.0 released 23 Nov 2026. 7 UI languages (no Bangla).
- Instagram and YouTube have **Balanced vs Strict** modes. Balanced lets you **watch one Reel/Short you deliberately open** but blocks the feed. Strict also covers Stories, Highlights and Subscriptions.
- TikTok: **the first swipe to the next video sends you back to the start**. This is a clever way to block "the infinite" without blocking video.
- Reliability: **notifies you if protection stops in the background**, and sets up Autostart on Xiaomi/Redmi/POCO.
- Stats: blocks by day/week/month, **busiest hour**, "curtain time" and a daily streak. Reads screen structure, not text.
- F-Droid flags "Tracking" because of **opt-in** telemetry (random install ID and counts). It is off by default.

**StopScroll: Block Reels Shorts (iOS), Moumen Hamada**
- iOS/iPadOS/macOS. 3.7★ from 3 ratings. Free with Premium IAP at $7.99 and $29.99 (monthly/yearly, with a trial).
- Opens the social platforms in its **own built-in browser** that filters out short video on YouTube, Instagram, TikTok, Facebook and Snapchat.
- Modes: Block All, Day Limit (precise to hours and minutes), Break Mode. Analytics by platform and day. Premium removes ads and adds custom breaks.
- Privacy label: "Data Not Collected". Too few reviews to identify praise or complaint themes.

**UNDOOMED: Reels & Feed Blocker (iOS), ARCKONE**
- iOS. 4.4★ from 110 ratings. Plus $1.99/mo or $11.99/yr; Pro $2.99/mo, $17.99/yr or **$29.99 lifetime**.
- Private browser that loads each network's mobile web version and filters Reels, Stories, Shorts, Explore, suggested posts, **autoplay and infinite scroll** across 7 networks.
- Clever: a **"Messages Only" mode**; limits that at the cap can **lock, switch to Messages Only, or go home**; a "Clarity Score" (9-99) with weekly recaps; a PIN Parent Lock; widgets.
- Privacy: no account or cloud. Analytics is **opt-in**; the label lists Device ID and product interaction as not linked to the user.
- Praise: removes Explore but keeps group chats; finally cuts short video; fair price.
- Complaints: slow; Marketplace links bounce to the FB app; no message notifications.

**Other entrants found (one line each)**
- **Reelax – Scroll tracker** (Product Hunt; free on Google Play; built by a teen): counts reels and shorts across IG, TikTok and YT, with a daily count threshold. Enforcement is unclear.
- **Social Sentry** (Android, free, offline, no telemetry): per-app toggles that stop short-video autoplay and access.
- **BlockBuzz** (Android, 2025, 37 installs): blocks IG Reels, YT Shorts and Snapchat Spotlight.
- **Dopamine Shelter / 도파민쉼터** (Korea, Android): blocks only short-form, not the whole app.
- **Sane Scrolling** (Android, built by a Reddit developer, covered by Android Authority in Nov 2024): blocks short video on YT, TikTok, Snapchat and IG.
- **SocialLite** and **Nope** (iOS, 2026): web-wrapper Reels/Shorts blockers.
- **Scrolless: Feed Blocker** (iOS, Floersch Engineering; 5.0★ from 9; **one-time $4.99**): works in Safari, adds a **12-hour delay before any change that weakens blocking**, and has a YouTube Shorts redirect that lets you watch a single Short without the feed.
- **RepsForReels** (iOS): earn reels with exercise. **Thumbo**, **DigiPaws** and **Nudge** are open-source or free Android options mentioned in DEV roundups (details unverified).
- **"Scroll Lock"**: no mobile product with this name found. The closest is the "ScrollBlock" Firefox add-on (MIT; PIN-locked site blocking and nudges on 9 sites).

### General screen-time and blocking apps

**AppBlock, MobileSoft s.r.o. (Czech Republic)**
- Android, iOS and a Chrome extension. 4.67★ from 253K ratings; about 11.1M installs. Subscription (RevenueCat and Superwall paywalls).
- Android-only **section blocking**: Instagram Reels and Stories, YouTube Shorts, Snapchat Spotlight, WhatsApp Status. Uses Accessibility.
- Core: app, site and keyword blocking; time and launch limits; schedules triggered by **time, location or Wi-Fi**; Quick Block; several Strict Mode variants including uninstall protection.
- Privacy: no ads are shown, but the SDK scan finds Facebook, AppLovin and AdMob SDKs, **AppsFlyer and Singular attribution**, and Firebase/GA analytics.
- Strength: the most complete section-blocking feature set among large incumbents. Weakness: heavy tracker footprint and paywalls.

**one sec, riedel.wtf (Germany)**
- Android, iOS and browser extension. Android 4.65★ from 47K ratings, about 2M installs. Free for 1 app; Pro is about $19.99/yr.
- Mechanism: delay plus **breathing exercise** and an "Do you really want to open X?" prompt before a target app opens. iOS uses Shortcuts automations and the Screen Time API; Android uses Accessibility.
- Android-only **"Remove In-App Distractions"** (Reels, Shorts). Its help centre states this is impossible on iOS.
- Backed by a peer-reviewed PNAS study, though the developer co-authored it.
- SDKs: Firebase, Sentry, RevenueCat. Claims data stays offline.
- Praise: gentle friction that works for the first weeks; quick setup; research-backed.
- Complaints: people tap through on autopilot ("habituation"); $19.99/yr feels steep once the novelty fades; interception stops until the app is force-quit; feels like a guilt trip.

**Opal, Opal OS Corporation (US)**
- iOS (4.7★ from about 92K ratings, Editors' Choice) and Android (about 4.6★ from about 6K ratings per a blog; unverified; uses Accessibility on Android 14+).
- Pricing: $99.99/yr, $19.99/mo, weekly plans, **$399 lifetime**; free tier = 1 rule; student discount.
- Features: sessions and schedules; app limits; **Deep Focus** (cannot be cancelled; paid); a "Waiting Room" delay with adjustable **"Resistance"**; Focus Score; gems and milestones; friend leaderboard; Live Activities; Vacation Mode.
- No in-app section blocking: it blocks whole apps.
- Privacy label: **identifiers used to track you**; email, user ID, usage data linked to you; an **account is required**.
- Praise: real behaviour change from scheduled blocks; polished design; Deep Focus survives uninstall.
- Complaints: price and trial-to-charge surprises; blocking silently stops after an iOS update; app locks poorly synced with focus modes.

**ScreenZen (US)**
- iOS, Android, macOS, Windows. Android 4.72★ from 37K ratings, about 1.3M installs; site claims 500K monthly users and 30K+ ratings at 4.8★.
- **Completely free, funded by donations** (tips $5-40). Halo hardware puck is $49.
- Features: configurable delay before opening; **escalating delay**; limited daily opens; cooldowns between sessions; daily limits; schedules; **intention prompt** ("what are you seeking?"); an extra task to unlock; a **checklist of things to do instead**; friends for accountability; streaks; settings lock; prevent-uninstall on Android.
- Reels/Shorts-specific blocking: not documented.
- Privacy: no account for the core app, but **anonymous analytics to its own servers**; SDK scan shows Firebase and Smartlook (session replay).
- Praise: free with no paywall; limited unlocks and extra-task unlocks work; "helped me immensely".
- Complaints: the default pause is easy to dismiss on autopilot; a forgotten passcode with prevent-uninstall locks you out (one Trustpilot review); the "Open" button is over-sensitive.

**Clearspace (US, YC-backed)**
- iOS (4.7★ from 9K ratings); Android availability unclear. Premium is about $44.99-49.99/yr; family plan $79.99; free for students per one review.
- Features: breathing pause on open; **earn minutes with push-ups or squats counted by the camera**; open-count and time allowances; schedules; challenges and streaks; accountability partners; strict mode.
- Privacy label: **Contact Info and Usage Data used for tracking**; health, contacts and identifiers linked to you.
- Praise: forced pause plus push-ups make opens deliberate; stricter than others.
- Complaints: push-up detection is finicky (distance from the camera); apps stay blocked on unused days; not ADHD-friendly; free tier limited to 1 app.

**Jomo (France)**
- iOS, iPad, Mac, Vision Pro. 4.8★ from 2.6K ratings. Plus $5.99/mo, $29.99/yr or about $99.99 lifetime; family plans.
- Screen Time API. Features: Locks with **N opens per day**; **habit-based unlocks** (earn Instagram time after a to-do, e.g. making your bed); budgets; Strict Mode lasting N days; breaks with a 5-second delay; NFC-tag break exercises; rule templates; custom block screens with tips; squads.
- Privacy label: name, email, IDs and usage linked to you.
- Praise: the most customisable rules; responsive developer; less screen time.
- Complaints: trial-to-charge; Strict mode bypassed by changing the date; confusing permission setup; streak pressure.

**Brick (US hardware)**
- **$59 NFC puck** ($47 on sale); Brick Night $129 (Bluetooth, room-based). iOS 18+ and Android 12+ apps. No subscription mentioned.
- Tap the phone on the Brick to start or end a block. Modes (which apps per mode), schedules, remote start (but ending a block **requires the physical tap**), Strict Mode (no deleting the app), weekly "time regained". Limited emergency unbricks.
- Praise (Tom's Guide, ABC, WhistleOut): the physical separation really works.
- Complaints: forgetting the puck leaves you locked out; failed first NFC taps; apps not re-locking (early software); emergency passes take the edge off.

**Freedom (US)**
- Android (3.96★ from 8.4K ratings, 2M installs), iOS (4.5★), Mac, Windows, ChromeOS. About $39.99/yr; account required.
- **Cross-device synced sessions**; blocks apps, sites or the whole internet; schedules; Locked Mode; Device Admin plus Accessibility on Android.
- SDKs: Kochava, Braze, Firebase, Intercom.
- Praise: cross-device blocking (desktop users rate it best).
- Complaints: renews with no reminder; blocklists stop applying on iOS (Apple API); bypassed by reinstalling.

**StayFree, ST Pulse / "by Sensor Tower"**
- Android (4.61★ from 283K ratings, 20.6M installs), plus iOS and desktop/browser companions. Free and "ad-free", but the SDK scan shows Amplitude, Singular, and Google/Facebook ad SDKs.
- Strong on tracking: usage history across devices, **website usage**, **CSV export**, over-use reminders, limits, focus mode and sleep mode.
- No documented Reels/Shorts section blocking.
- **Ownership note:** published under Sensor Tower, a market-intelligence company. This is a privacy talking point for competitors (fact; any data use beyond the privacy policy is not established).

**ActionDash, ST Pulse / Sensor Tower**
- Android. 4.28★ from 69K ratings; 6.3M installs. Free, no IAP or ads currently.
- Digital-Wellbeing-style dashboard: per-app time, launches, notifications, unlocks; app limits; focus and sleep modes; uses Accessibility to block sites. No short-video features.

**Digital Wellbeing (Google)**
- Built into Android (4.01★ from 1.5M ratings). Free.
- Dashboard (time, notifications, unlocks); per-app timers; Focus mode with "Take a break"; Bedtime mode (grayscale, DND).
- **Android 17 "Pause Point"** (announced May 2026, Pixels first): a **10-second delay** before chosen apps, then breathe, set a session timer, view favourite photos or jump to an alternative (e.g. an audiobook). **You must restart the phone to turn it off.**
- No in-app section blocking. A redesign of App Timers (multi-app limits) was spotted in teardowns.

**Apple Screen Time**
- Built into iOS. App Limits, Downtime, Communication Limits, Content restrictions and Family Sharing.
- Whole-app limits only. "One more minute" and "Ignore limit" are easy bypasses without a passcode.
- iOS 26 has reports of limits failing and DeviceActivity thresholds not firing, which also breaks third-party apps built on the API (developer forum reports).

**YourHour, Mindefy Labs (India)**
- Android. 4.4★ from 77K ratings; 4.6M installs. **Ads plus IAP**; ad SDKs (Google, Facebook, Unity).
- **Reel Blocker** for Instagram Reels, YouTube Shorts and Facebook Reels (Accessibility); per-app and daily limits; Strict Mode; **floating usage timer**; "Mindful Pause" breathing/reflection prompt; **PDF/XLSX reports**; Android TV support.
- Claims usage data is stored on the device and tracking works offline.
- Relevance: South-Asian developer, large install base in the region, so the closest regional incumbent to Reelity.

**Stay Focused, INNOXAPPS (India)**
- Android. 4.53★ from 176K ratings; 6.4M installs. Ads plus IAP.
- Blocks Shorts and Reels (YouTube, Instagram, Facebook), apps, sites and keywords; schedules and location triggers; Strict Mode with "no easy off"; Device Admin uninstall protection; Pomodoro timer; strict alarm; notification blocking.
- SDKs: AdMob, Firebase. Marketing claim of "47% less screen time in week 1" (unverified).

**Lock Me Out, TEQTIC Apps**
- Android. 4.53★ from 11K ratings; about 1M installs. IAP premium.
- Usage-based and scheduled lockouts, location locks, lock-screen-only mode, password, anti-uninstall and anti-tamper (premium).
- Very light SDK footprint (only Google dev tools found). No short-video section blocking.

**Forest, Seekrtech (Taiwan)**
- Android (4.47★ from 814K ratings, 50M+ installs; ads plus IAP) and iOS ($3.99 one-time).
- Focus timer that grows a virtual tree, which dies if you leave. Allow-list blocker (Accessibility on Android); friend focus rooms; leaderboard; coins plant **real trees**.
- Heavy SDK load (7 ad networks, AppsFlyer, Amplitude).
- Praise: one-time price; the tree mechanic is sticky.
- Complaints: guilt backfires; trivially bypassed by using another device; weak as a blocker.

**BlockSite**
- Android 3.9★ from 57K ratings; 12.7M installs. Ads plus subscription.
- App and site blocking (5 apps free); keyword block; schedule; Pomodoro; **redirect mode**; custom block pages; password and uninstall prevention; device sync.
- Privacy: "receives and analyzes aggregated de-identified information about your mobile data and app use"; SDKs include Braze, AppsFlyer and OneSignal. Lowest rating among the big incumbents.

**Minimalist launchers**
- **minimalist phone** (Focus Experts, Estonia; 4.57★ from 52K ratings, 8.6M installs; IAP): icon-free home screen plus an app/site blocker and **"Block opening short videos"** for YouTube, Facebook, Instagram and Snapchat. Also schedules, time limits, notification filter and grayscale. SDKs include Mixpanel and Branch.
- **Olauncher** (4.85★ from 85K ratings, 2.7M installs): free, GPL-3 open source, collects no data. It reduces temptation through a text-only home screen but has **no short-video features**.
- **Niagara Launcher**: minimal list launcher with no documented short-video controls (not researched in depth).

**Regain**
- Name collision. "Regain: Screen Time Control" (iOS, Unikwork; app blocker, Pomodoro, tracker) and an Android "Regain" by EpowerX Labs. The Android listing on Cafebazaar claims strict blocking of IG Reels, YT Shorts, Snapchat Spotlight and FB Reels with a freemium subscription ($3-50/mo range per AlternativeTo). No Play rating found. Treat as low-confidence.

**YouTube (native Shorts limit)**
- Since **22 Oct 2025**: Settings → Time management → Shorts feed limit, from 15 min to 2 h, later including **0 min, which removes the Shorts feed**.
- For adults it is a **dismissible nudge**. For supervised teens (from Jan 2026) parents set 0-120 min and it is **non-dismissible**.
- Impact: a free, first-party baseline for YouTube. Third-party apps must offer what it lacks: cross-platform coverage, counting, real enforcement and friction.

---

## 4. Patterns that win

1. **Remove the feed, keep the app.** The most-praised short-video apps (ScrollGuard, Scrolless, UNDOOMED, one sec's Android feature) block only the Reels/Shorts surface and keep DMs, search and subscriptions. Whole-app blockers draw "I need Instagram for messages" complaints.
2. **Exceptions for intentional viewing.** "Allow a reel sent in DMs" (Scrolless), "watch one Reel you open" (AwayDoomscrollin'), the Shorts single-video redirect (Scrolless iOS) and "Messages Only" (UNDOOMED) all separate *intent* from the *infinite feed*. Reviewers prefer this to blanket blocks.
3. **Friction that grows.** Escalating waits (Decafly, ScreenZen, Scrolln't, Opal "Resistance") beat fixed pauses, which users learn to tap through within about 2 weeks (the one sec complaint).
4. **Effortful unlocks.** Typing or math (Scrolln't), extra tasks (ScreenZen), push-ups (Clearspace), habits (Jomo) and NFC hardware (Brick, Halo). The more effort, the stronger the testimonials. Reelity's "type a sentence" is in this winning group.
5. **Limited, finite escape hatches.** Limited pauses (ScrollGuard), limited unlocks (ScreenZen) and finite emergency unbricks (Brick) prevent lockout rage while keeping limits meaningful. Nobody escalates these into **strikes leading to a timed lockout**, which is Reelity's open lane.
6. **Free or one-time pricing earns goodwill.** ScreenZen (free, donations), Scrolless (free, open source), Forest iOS ($3.99) and Reel Killer (one-time) get the warmest reviews. Subscriptions are the number-one complaint category (about 24% of 1-3★ reviews in one analysis).
7. **Visible counting.** Live counters (Thumbo overlay, ReelCounter floating button, YourHour floating timer) make the habit concrete. Counting *videos* rather than minutes is rare: only ReelCounter, Thumbo, Reelax and Reelity.
8. **Reliability tooling on Android.** Apps that alert when the Accessibility service dies and guide OEM autostart or battery settings (AwayDoomscrollin') address the number-one silent-failure cause (Xiaomi/Samsung killing services).
9. **Text/label-based detection** (Scrolln't, AwayDoomscrollin' structure reading) survives Meta's frequent resource-ID changes better than ID matching.
10. **Social accountability as an option, not a requirement.** Partner-held passwords (ScrollGuard), friend approval (Focsy), friend battles (Thumbo) and squads (Jomo) add commitment without forcing an account on everyone.
11. **Cross-device coverage.** Freedom's and ScreenZen's best reviews come from people who block on phone *and* desktop. Reelity's extension plus Android app fits this.

## 5. Common complaints (category-wide)

1. **Subscription surprise / trial auto-charge** (Opal, Jomo, Freedom, one sec). Biggest share of negative reviews (about 24% in Unstar's 1-3★ analysis; methodology unverified).
2. **Too easy to bypass** (about 19%): tapping through pauses, "One more minute", reinstalling (Freedom), changing the date (Jomo), using another device (Forest).
3. **Silently stops working** (about 10-16%): iOS Screen Time permission lost after updates (Opal, Freedom, Jomo); Android services killed by battery optimisation; detection breaking after Instagram/YouTube updates.
4. **Guilt and gamification backfire** (about 12%): dead trees (Forest), streak pressure (Jomo), guilt-trip breathing (one sec). DoomLock markets itself on *no* streaks or guilt for this reason.
5. **Lockout fear**: forgotten passcode plus prevent-uninstall (ScreenZen), forgotten hardware puck (Brick), apps blocked on days they were not used (Clearspace).
6. **iOS can't do it natively**: Safari or web-wrapper workarounds do not cover the native apps users actually use (ScrollGuard iOS, StopScroll, UNDOOMED reviews).
7. **Paywalled basics**: free tier limited to 1 app or 1 rule (one sec, Clearspace, Opal); custom filters paywalled (ScrollGuard).
8. **Privacy contradictions**: "data stays on device" claims next to Firebase, Mixpanel, AppsFlyer or session-replay SDKs; tracking identifiers in Opal's and Clearspace's labels; Sensor Tower ownership of StayFree/ActionDash.
9. **Setup confusion**: confusing permission flows (Jomo, Brick partial-permission failures, Accessibility warnings on Android).
10. **UI/performance issues in web-wrapper apps**: slow loads, missing pinch-zoom, links that bounce to the native app (UNDOOMED, ScrollGuard iOS).

## 6. Notes for Reelity (brief)

- **Already differentiated:** strikes leading to an hours-long lockout (no one else has it); type-a-sentence friction; counting videos *and* time; browser extension plus Android; MIT open source; no INTERNET permission.
- **Not unique:** "privacy-first/offline" is also claimed by DoomLock (no INTERNET), Scrolless (open source, no analytics), AwayDoomscrollin' (GPL), Reel Killer and Social Sentry. Privacy must be *provable* (open source, no INTERNET permission, reproducible builds, F-Droid) to stand out.
- **Gaps to consider:** DM/deliberate-reel exception; growing waits; service-killed alerts and OEM autostart help; a live counter overlay; Explore/Stories coverage; Snapchat Spotlight; a widget; optional partner-held PIN; Bangla localisation (no competitor found offering Bangla; unverified).
- **Threat:** YouTube's native 0-minute Shorts limit and Android 17 Pause Point raise the baseline. Reelity's value has to be cross-platform, counting and *enforcement*.

---

## 7. Sources

Store listings and mirrors
- https://appgoblin.info/apps/com.luderapp.scrollguard
- https://apps.apple.com/us/app/scrollguard-block-reels/id6754183872
- https://alternativeto.net/software/scrollguard/about
- https://www.producthunt.com/p/scrollguard/scrollguard-2
- https://www.producthunt.com/p/scrollguard/scrollguard-for-ios
- https://appgoblin.info/apps/com.scrolless.app
- https://play.google.com/store/apps/details?id=com.scrolless.app
- https://apps.apple.com/us/app/id6758870122
- https://appgoblin.info/apps/com.focsy
- https://play.google.com/store/apps/details?id=com.focsy
- https://appgoblin.info/apps/com.decafly.app
- https://appgoblin.info/apps/com.reelcounter.app
- https://appgoblin.info/apps/com.reelscounter.app
- https://www.producthunt.com/p/reelcounter
- https://appgoblin.info/apps/app.thumbo
- https://play.google.com/store/apps/details?id=dev.noscroll.app
- https://sonugp2003.github.io/pyrbit/unscroll.html
- https://appgoblin.info/apps/com.devsig.zeroscroll
- https://www.producthunt.com/p/reel-killer
- https://www.producthunt.com/p/scrolln-t/scrolln-t
- https://f-droid.org/en/packages/com.resolvecommunity.awaydoomscrollin/
- https://apps.apple.com/us/app/-/id6760980801
- https://apps.apple.com/app/id6751837079
- https://www.producthunt.com/posts/1177117 (Reelax)
- https://sourceforge.net/app/social-sentry/android/
- https://appgoblin.info/apps/com.block.buzz
- https://play.google.com/store/apps/details?id=com.doshim.app
- https://apps.apple.com/us/app/socialliteapp/id6757661674
- https://apps.apple.com/us/app/-/id6768192042
- https://addons.mozilla.org/firefox/addon/scrollblock/
- https://appgoblin.info/apps/cz.mobilesoft.appblock
- https://appblock.app/block-reels-shorts-stories-and-spotlight-on-android-with-appblock/
- https://appgoblin.info/apps/wtf.riedel.onesec
- https://feedback.one-sec.app/help/articles/0145042-remove-in-app-distractions-reels-shorts-android
- https://apps.apple.com/US/app/id1497465230
- https://www.autonomous.ai/ourblog/opal-app-review
- https://www.apkmirror.com/apk/opal-the-focus-company/opal-screen-time-limit-timer/
- https://appgoblin.info/apps/com.screenzen
- https://www.screenzen.co/
- https://habitdoom.com/blog/screenzen-alternative-iphone
- https://www.trustpilot.com/review/screenzen.co
- https://apps.apple.com/us/app/-/id1572515807
- https://www.marketplace.org/episode/2026/01/02/trying-to-stay-off-your-phone-theres-an-app-for-that
- https://justuseapp.com/en/app/1572515807/clearspace-reduce-screen-time/reviews
- https://apps.apple.com/US/app/id1609960918
- https://jomo.so/pricing
- https://getbrick.com/
- https://www.tomsguide.com/uk/phones/brick-review
- https://manofmany.com/tech/brick-app-blocker-review-analysis
- https://www.whistleout.com/CellPhones/Apps/brick-for-phone-limits-app-review
- https://appgoblin.info/apps/to.freedom.android2
- https://appgoblin.info/apps/com.burockgames.timeclocker
- https://appgoblin.info/apps/com.actiondash.playstore
- https://appgoblin.info/apps/com.google.android.apps.wellbeing
- https://appgoblin.info/apps/com.mindefy.phoneaddiction.mobilepe
- https://appgoblin.info/apps/com.stayfocused
- https://appgoblin.info/apps/com.teqtic.lockmeout
- https://appgoblin.info/apps/cc.forestapp
- https://appgoblin.info/apps/co.blocksite
- https://appgoblin.info/apps/com.qqlabs.minimalistlauncher
- https://appgoblin.info/apps/app.olauncher
- https://cafebazaar.ir/app/ai.regainapp?l=en
- https://alternativeto.net/software/regain-screen-time--focus/about
- https://apps.apple.com/us/app/-/id6749575953

Reviews, analyses and news
- https://unstar.app/de/blog/opal-forest-freedom-one-sec-jomo-screen-time-apps-ranked-2026
- https://makeheadway.com/blog/opal-app-review/
- https://makeheadway.com/blog/one-sec-app-review/
- https://www.techradar.com/computing/websites-apps/one-sec
- https://www.whistleout.com/CellPhones/Apps/one-sec-app-review
- https://www.refinery29.com/en-gb/one-sec-app-review
- https://gadgets.beebom.com/news/android-17-new-pause-point-feature-wants-you-to-stop-doomscrolling
- https://www.businesstoday.in/technology/story/google-pause-point-android-17-10-second-delay-before-opening-apps-531216-2026-05-13
- https://www.androidauthority.com/youtube-time-limit-3731375
- https://techcrunch.com/2025/10/22/youtube-adds-at-timer-for-you-to-stop-scrolling-shorts
- https://9to5google.com/2025/10/22/youtubes-new-daily-timer-stops-you-from-wasting-all-your-time-watching-shorts/
- https://gulfnews.com/technology/media/tired-of-endless-scrolling-youtube-adds-option-to-disable-shorts-feed-1.500508479
- https://dataconomy.com/2026/01/15/youtube-launches-strict-shorts-limits-to-curb-teen-screen-addiction/
- https://www.foxnews.com/tech/youtube-lets-parents-limit-block-shorts-teens
- https://www.androidauthority.com/sane-scrolling-app-block-shorts-videos-3504155
- https://dev.to/astraedus/best-free-app-blockers-for-android-2026-2eo2
- https://discussions.apple.com/thread/256200635
- https://developer.apple.com/forums/thread/819997
- https://www.idownloadblog.com/?p=1056388

_Limitations: Reddit could not be queried directly (blocked for the research tool), so community sentiment comes from store reviews, Trustpilot, Product Hunt and review blogs. Several blogs (Autonomous.ai, Habit Doom, Unstar) sell competing products or sponsored placements. AppGoblin installs and revenue are estimates. Google Play Data Safety sections were not readable directly, so privacy rows rely on developer statements and AppGoblin SDK scans._
