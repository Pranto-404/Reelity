#!/usr/bin/env bash
# End-to-end test of the whole-app blocker on an emulator (run by android-e2e.yml from the repository root).
# Uses the debug build (run-as lets the test write the app's own files) and :fakereels, which pretends to be TikTok.
set -euo pipefail

PKG=io.github.pranto404.reelity.debug
FAKE=com.zhiliaoapp.musically
OUT=e2e-out
mkdir -p "$OUT"
step() { echo; echo "=== $*"; }
# Screenshot plus a fresh dump of the screen's text (uiautomator sometimes fails once; never reuse an old dump).
shot() {
  adb exec-out screencap -p > "$OUT/$1.png"
  for _ in 1 2 3 4 5 6; do
    adb shell rm -f /sdcard/ui.xml
    for mode in "" "--compressed"; do
      msg=$(adb shell uiautomator dump $mode /sdcard/ui.xml 2>&1 || true)
      if echo "$msg" | grep -q "dumped to"; then
        adb pull /sdcard/ui.xml "$OUT/$1.xml" >/dev/null
        return 0
      fi
      echo "uiautomator ($1 $mode): $msg"
    done
    adb shell dumpsys activity activities | grep -m1 -E "ResumedActivity" || true
    adb shell dumpsys window | grep -m2 -E "mCurrentFocus|mFocusedApp" || true
    # A tap on the empty top of the screen gives the front window focus if it has none.
    adb shell input tap 160 40
    sleep 2
  done
  echo "FAIL: could not read the screen for $1"
  exit 1
}
has() { grep -q "$2" "$OUT/$1.xml" || { echo "FAIL: '$2' not on screen in $1"; exit 1; }; }
# Taps the centre of the first node whose text contains $2 in dump $1.
tap() {
  read -r x y < <(python3 - "$OUT/$1.xml" "$2" <<'PY'
import re, sys, xml.etree.ElementTree as ET
for n in ET.parse(sys.argv[1]).iter('node'):
    if sys.argv[2] in (n.get('text') or ''):
        a, b, c, d = map(int, re.findall(r'\d+', n.get('bounds')))
        print((a + c) // 2, (b + d) // 2); break
else:
    sys.exit('not found: ' + sys.argv[2])
PY
  )
  adb shell input tap "$x" "$y"
}
# Writes $2 (a local file) into the app's private files/$1. Debug builds only (run-as).
put_file() {
  adb push "$2" "/data/local/tmp/reelity-$1" >/dev/null
  adb shell "cat /data/local/tmp/reelity-$1 | run-as $PKG sh -c 'mkdir -p files; cat > files/$1'"
  adb shell rm -f "/data/local/tmp/reelity-$1"
}
focus() { adb shell dumpsys window | grep -m1 mCurrentFocus || true; }
# Screenshot only (for windows uiautomator cannot read).
snap() { adb exec-out screencap -p > "$OUT/$1.png"; }
# Fails unless the focused window belongs to $1.
in_front() { focus | tee "$OUT/$2-focus.txt"; grep -q "$1" "$OUT/$2-focus.txt" || { echo "FAIL: $1 is not in front ($2)"; exit 1; }; }

step "Install Reelity (debug) and the fake reel app"
adb install -r android/app/build/outputs/apk/debug/app-debug.apk
adb install -r android/fakereels/build/outputs/apk/debug/fakereels-debug.apk
adb shell appops set "$PKG" GET_USAGE_STATS allow

step "Home screen sees usage access and asks for the blocker"
adb shell am start -W -n "$PKG/io.github.pranto404.reelity.MainActivity" >/dev/null
sleep 5
shot 1-home
has 1-home "Today on reel apps"
has 1-home "Turn on the blocker"

step "Turn on the blocker and set a 1-minute TikTok limit"
adb shell settings put secure enabled_accessibility_services "$PKG/io.github.pranto404.reelity.a11y.AppWatchService"
adb shell settings put secure accessibility_enabled 1
echo '{"android":{"appLimitsMin":{"tiktok":1}}}' > "$OUT/settings.json"
put_file settings.json "$OUT/settings.json"
adb exec-out run-as "$PKG" cat files/settings.json | tee "$OUT/settings-on-device.json"; echo
grep -q '"tiktok":1' "$OUT/settings-on-device.json" || { echo "FAIL: the limit was not written"; exit 1; }
adb shell settings get secure enabled_accessibility_services | tee "$OUT/a11y-enabled.txt"
adb shell dumpsys accessibility > "$OUT/dumpsys-accessibility.txt" || true
grep -i "AppWatchService" "$OUT/dumpsys-accessibility.txt" | head -5 || true
adb shell input keyevent KEYCODE_HOME
sleep 2
adb shell am start -W -n "$PKG/io.github.pranto404.reelity.MainActivity" >/dev/null
sleep 4
shot 2-home-blocker-on
if grep -q "Turn on the blocker" "$OUT/2-home-blocker-on.xml"; then echo "FAIL: the blocker is on but the app still asks to turn it on"; exit 1; fi

step "Use the fake TikTok past the limit: the timer must open the block screen"
adb shell am start -W -n "$FAKE/io.github.pranto404.fakereels.FakeReelsActivity" >/dev/null
sleep 80
snap 3-blocked
in_front BlockActivity 3-blocked

step "Unblock: wait, type the sentence (Done key), get a 5-minute break"
# uiautomator cannot read the block window on this emulator, so tap by screen position (the button sits at 2/3 height)
read -r W H < <(adb shell wm size | tail -1 | sed 's/.*: //; s/x/ /')
adb shell input tap $((W / 2)) $((H * 426 / 640))
sleep 34
snap 4-type
adb shell input text "I%schoose%sto%skeep%sscrolling"
sleep 1
snap 5-typed
adb shell input keyevent KEYCODE_ENTER
sleep 3
in_front "$FAKE" 6-after-unlock
adb exec-out run-as "$PKG" cat files/blockstate.json | tee "$OUT/blockstate-after-unlock.json"; echo
python3 - "$OUT/blockstate-after-unlock.json" <<'PY' || { echo "FAIL: no break was saved"; exit 1; }
import json, sys
s = json.load(open(sys.argv[1]))["apps"]["tiktok"]
assert s["breakUntil"] > 0 and len(s["unlocks"]) == 1, s
print("break saved, 1 strike")
PY

step "Home shows the break; a lockout blocks even under the limit"
adb shell am start -W -n "$PKG/io.github.pranto404.reelity.MainActivity" >/dev/null
sleep 4
shot 7-home-break
has 7-home-break "On a break until"
now=$(adb shell date +%s | tr -d '\r')
echo "{\"apps\":{\"tiktok\":{\"breakUntil\":0,\"lockUntil\":$(( (now + 3600) * 1000 )),\"unlocks\":[]}}}" > "$OUT/blockstate.json"
put_file blockstate.json "$OUT/blockstate.json"
echo '{}' > "$OUT/settings.json"
put_file settings.json "$OUT/settings.json"
adb shell input keyevent KEYCODE_HOME
sleep 2
adb shell am start -W -n "$FAKE/io.github.pranto404.fakereels.FakeReelsActivity" >/dev/null
sleep 5
snap 8-locked
in_front BlockActivity 8-locked

step "Back leaves to the home screen"
adb shell input keyevent KEYCODE_BACK
sleep 3
focus | tee "$OUT/focus-after-leave.txt"
if grep -q "$FAKE\|BlockActivity" "$OUT/focus-after-leave.txt"; then echo "FAIL: still in the reel app or the block screen after Back"; exit 1; fi

echo
echo "ALL E2E CHECKS PASSED"
