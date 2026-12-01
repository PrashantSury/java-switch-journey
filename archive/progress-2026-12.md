# 🗄️ Progress archive · December 2026

> [!IMPORTANT]
> Detail behind [PROGRESS.md](../PROGRESS.md) for December 2026: full evening / 10 PM score rows (dimensions and commits), the daily log and weekly reviews. PROGRESS.md keeps only the one-page summary.

> [!NOTE]
> **Legend:** 🧩 DSA · 🐞 Buggy · 🏦 Banking app · 🔁 redo · 🌅 morning session · 🌙 evening review · 🌒 10 PM check. Rubric: [PROGRAM.md](../docs/PROGRAM.md#-evening-scoring-rubric). November history: [progress-2026-11.md](progress-2026-11.md).

## 📝 Evening scores, December 2026

| Date | 🧩 DSA | 🐞 Buggy | 🏦 Banking | Evidence |
|---|---|---|---|---|
| Tue 1 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `437f048`, `7e186c9`, `f1c017a`, `2e895d3`), no chat answers; all dimensions skipped. Fresh clone `2e895d3`: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, ITs not run (no Docker) |

## 📝 Log, December 2026

| Date | Week/Day | Done | Notes |
|------|----------|------|-------|
| 1 Dec 2026 | W6 D40 | 🌅 Day 40 morning session: no student commits since `a7ba6d5` (27 Nov); Top K carried (day 2 of 2, guiding questions G1-G5 + partial skeleton); 🐞 **`Buggy07SmsFromPool`** handed out (Tue round, Arrays & Hashing, 22 tests verified against a correct version, 12/22 as shipped); 🏦 Task 1.1 carried (day 8, step 1 only + decision frame); redos Asteroid + LargestRect due | Scratch clone at `f36d549`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; `TopKFrequentElementsTest` 27/27 vs reference (not pushed). Day 39 Q7-Q8 write-ups moved to Pending. Housekeeping: `tasks/day35.md` → `archive/tasks/day35.md`, links re-pointed; this file started. No new mistakes; count stays 11 of 45-50 · [day40.md](../tasks/day40.md) |
| 1 Dec 2026 | W6 D40 | 🌙 Evening review: nothing new from Prashant (4th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change); cold recall stays 🔴 (pack in day38/day39). Tonight: Asteroid → Buggy07 → Top K → Task 1.1 step 1 · [day40.md](../tasks/day40.md#-evening-filled-by-the-evening-review) |
