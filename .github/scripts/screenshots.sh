#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot start "Start"
tap "Start"
adb exec-out screencap -p > screenshots/playing.png
sleep 11
shot result "Play again"
