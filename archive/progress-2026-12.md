# 🗄️ Progress archive · December 2026

> [!IMPORTANT]
> Detail behind [PROGRESS.md](../PROGRESS.md) for December 2026: full evening / 10 PM score rows (dimensions and commits), the daily log and weekly reviews. PROGRESS.md keeps only the one-page summary.

> [!NOTE]
> **Legend:** 🧩 DSA · 🐞 Buggy · 🏦 Banking app · 🔁 redo · 🌅 morning session · 🌙 evening review · 🌒 10 PM check. Rubric: [PROGRAM.md](../docs/PROGRAM.md#-evening-scoring-rubric). November history: [progress-2026-11.md](progress-2026-11.md).

## 📝 Evening scores, December 2026

| Date | 🧩 DSA | 🐞 Buggy | 🏦 Banking | Evidence |
|---|---|---|---|---|
| Tue 1 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `437f048`, `7e186c9`, `f1c017a`, `2e895d3`), no chat answers; all dimensions skipped. Fresh clone `2e895d3`: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, ITs not run (no Docker) |
| Wed 2 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `3fe7ce7`, `2ac5e7c`, `5343e4a`, ~6:13 AM IST; last student code `a7ba6d5`, 27 Nov), no chat answers; all dimensions skipped. Fresh clone `5343e4a`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, ITs not run (no Docker) |

## 📝 Log, December 2026

| Date | Week/Day | Done | Notes |
|------|----------|------|-------|
| 1 Dec 2026 | W6 D40 | 🌅 Day 40 morning session: no student commits since `a7ba6d5` (27 Nov); Top K carried (day 2 of 2, guiding questions G1-G5 + partial skeleton); 🐞 **`Buggy07SmsFromPool`** handed out (Tue round, Arrays & Hashing, 22 tests verified against a correct version, 12/22 as shipped); 🏦 Task 1.1 carried (day 8, step 1 only + decision frame); redos Asteroid + LargestRect due | Scratch clone at `f36d549`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; `TopKFrequentElementsTest` 27/27 vs reference (not pushed). Day 39 Q7-Q8 write-ups moved to Pending. Housekeeping: `tasks/day35.md` → `archive/tasks/day35.md`, links re-pointed; this file started. No new mistakes; count stays 11 of 45-50 · [day40.md](../tasks/day40.md) |
| 1 Dec 2026 | W6 D40 | 🌙 Evening review: nothing new from Prashant (4th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change); cold recall stays 🔴 (pack in day38/day39). Tonight: Asteroid → Buggy07 → Top K → Task 1.1 step 1 · [day40.md](../tasks/day40.md#-evening-filled-by-the-evening-review) |
| 2 Dec 2026 | W6 D41 | 🌅 Day 41 morning session: no student commits since `a7ba6d5` (27 Nov), no 1 Dec 10 PM check; Top K carried (day 3, near-full skeleton, 4 blanks); 🐞 `Buggy07` carried into the Wed slot; 🏦 Task 1.1 carried (day 9, step 1 as 1a + 1b); redos Asteroid + LargestRect due again | Scratch clone at `299b453`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; `TopKFrequentElementsTest` 27/27 vs reference and vs the filled skeleton (neither pushed). Redo queue moved one day (Tue 1 pair missed, not failed); last graduation Fri 5 Feb 2027. Housekeeping: `tasks/day36.md` → `archive/tasks/day36.md`, links re-pointed. No new mistakes; count stays 11 of 45-50 (ceiling ~44 at one a weekday) · [day41.md](../tasks/day41.md) |
| 2 Dec 2026 | W6 D41 | 🌙 Evening review: nothing new from Prashant (5th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change), Asteroid + LargestRect moved to Thu 3 Dec, later queue one day later (last graduation Sat 6 Feb 2027). Count stays 11 of 45-50. Tomorrow: Top K pseudocode first → Task 1.1 step 1 → Buggy07 → 2 redos · [day41.md](../tasks/day41.md#-evening-filled-by-the-evening-review) |
| 3 Dec 2026 | W6 D42 | 🌅 Day 42 morning session: no student commits since `a7ba6d5` (27 Nov), 6th quiet day; Top K carried (day 4, full skeleton, 2 condition blanks); 🐞 `Buggy07` in the Thu slot (no new round); 🏦 Task 1.1 carried (day 10, decisions as A/B choices); redos Asteroid + LargestRect due | Scratch clone at `a0143ef`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; day-4 skeleton filled 27/27 (not pushed). Redo dates unchanged (moved at the 2 Dec evening review). Housekeeping: `tasks/day37.md` → `archive/tasks/day37.md`, links re-pointed. No new mistakes; count stays 11 of 45-50 (ceiling ~43 at one a weekday) · [day42.md](../tasks/day42.md) |
