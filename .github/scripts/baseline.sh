#!/usr/bin/env bash
# Emulyator ichida ishlaydi (android-emulator-runner). MODE: profile | benchmark | both
set -uo pipefail
MODE="${MODE:-both}"
rc=0
if [[ "$MODE" == "profile" || "$MODE" == "both" ]]; then
  ./gradlew :app:generateBaselineProfile -Pabi=x86_64 --stacktrace || rc=1
fi
if [[ "$MODE" == "benchmark" || "$MODE" == "both" ]]; then
  ./gradlew :baselineprofile:connectedBenchmarkAndroidTest -Pabi=x86_64 \
    -Pandroid.testInstrumentationRunnerArguments.androidx.benchmark.suppressErrors=EMULATOR,LOW-BATTERY,UNLOCKED \
    -Pandroid.testInstrumentationRunnerArguments.androidx.benchmark.enabledRules=macrobenchmark \
    --stacktrace || rc=1
fi
exit $rc
