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
| Thu 3 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `0b0cd7d`, `a9e6a96`, `c9491f3`, ~6:18 AM IST; last student code `a7ba6d5`, 27 Nov), no chat answers on record; all dimensions skipped. Fresh clone `c9491f3`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, integration tests not run (no Docker) |
| Fri 4 Dec | — | — | — | Recorded at the 5 Dec morning session: no student commits on 4 Dec (remote tip `2cf4556`, Day 42 10 PM check; last student code `a7ba6d5`, 27 Nov), no chat answers; Friday's morning and evening pushes never landed (approval timed out), so no review on record; all dimensions skipped |
| Sat 5 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `8aa45fd`, `db4e78a`, ~6:15 AM IST, and weekly review `98d3a7f`, ~2:13 PM IST; last student code `a7ba6d5`, 27 Nov), no chat answers; all dimensions skipped. Fresh clone `98d3a7f`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, integration tests not run (no Docker) |
| Sun 6 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `2150c67`, `9a27ffc`, `797202a`, `c8e6e8e`, ~6:11 AM IST; last student code `a7ba6d5`, 27 Nov), no chat answers; all dimensions skipped. Fresh clone `c8e6e8e`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, integration tests not run (no Docker) |
| Mon 7 Dec (🌙 ~8 PM) | — | — | — | No student commits (only Lumi morning `ce8e5d0`, `8817a85`, ~6:09 AM IST; last student code `a7ba6d5`, 27 Nov), no chat answers; all dimensions skipped. Fresh clone `8817a85`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, integration tests not run (no Docker) |

## 📅 Weekly reviews, December 2026

### 📆 Weekly review · 29 Nov – 5 Dec 2026

> [!NOTE]
> Written Sat 5 Dec, ~2:15 PM IST, from commits on `main`, PROGRESS.md, PROBLEMS.md, banking-app/TASKS.md, revision/redo-schedule.md, revision/mistakes/dsa.md + spring.md, the day38–day43 Evening / End of day tables, this file, [progress-2026-11.md](progress-2026-11.md) and chat. **Data is thin:** no student commits and no graded chat answers this week, so there is nothing new to score; Sat 28 Nov was quiet too.

#### 📊 Verified items this week vs last week

| | Last week (22–28 Nov) | This week (29 Nov – 5 Dec) |
|---|---|---|
| 🧩 DSA verified | 2: `TwoSum` 19/19 (23 Nov), `GroupAnagrams` 22/22 (27 Nov) | 0 (`TopKFrequentElements` 0/27, assigned 30 Nov) |
| 🐞 Buggy rounds | 1: `Day06FirstUniqueCode` 20/20 (27 Nov) | 0 (`Buggy07SmsFromPool` 12/22 as shipped 1 Dec) |
| 🏦 Banking tasks | 0 (Task 1.1 Q4–Q7 ✅ in chat 27 Nov, no code) | 0 (Task 1.1 still 0/2, no V2) |
| Student commits | 4 (`3a620f4` 23 Nov; `663077f`, `6e3e459`, `a7ba6d5` 27 Nov) | 0 (last student code `a7ba6d5`, 27 Nov 9:33 PM IST) |
| Days with student work | 2 of 7 (23, 27 Nov) | 0 of 7 |

- **Count:** 11 of 45–50 verified. 30 weekdays left from Mon 7 Dec to Fri 15 Jan → ceiling **41** at one problem a weekday; 45 needs ~5.7 a week vs the measured 2.2 a week (29 Nov projection) and 0 this week.
- **Scores:** 🧩 DSA 6 (23 Nov) → 8 (27 Nov), then unscored 28 Nov – 4 Dec · 🐞 Buggy 8 (27 Nov), then unscored · 🏦 Banking unscored every day since tracking began (24 Nov). The last two real scores were rising; there is no data this week to say whether that held.

#### 🔁 Redo results

| Result | This week | Last week |
|---|---|---|
| ✅ clean cold | none | none |
| 🔶 hint / fix / not cold | none | `CarFleetRedoNov20` 37/37 but a copy of the original (27 Nov) |
| ⏭️ missed (not failed) | `AsteroidCollision` and `Day04LargestRectangle` missed every day 29 Nov – 4 Dec, moved daily | `AsteroidCollision` (comments went into the original, 27 Nov), plus the Sat 28 pair |

- **Keeps slipping, not resetting:** `AsteroidCollision` due since **1 Nov** (never redone, 0/28), `Day04LargestRectangle` due since 6 Nov (0/36). Not-cold copies: `ScoreOfParentheses`, `RemoveKAdjacentDuplicates` (16 Nov), `CarFleet` (27 Nov) all repeat their gap.
- Last graduation date slid from Sat 30 Jan 2027 (22 Nov) to **Mon 8 Feb 2027** (5 Dec) from missed pairs alone.

#### 🧠 Recurring conceptual themes (no new entries this week)

- **Frequency counting:** counts, not sums (ValidAnagram, 19 Nov); alphabet index vs string position (Day06, 21 Nov, and Q10, 27 Nov).
- **Cold recall:** every redo since 16 Nov was copied or skipped; classed 🔴 Weak since 27 Nov.
- **Solving without the skeleton:** TwoSum and GroupAnagrams both closed on day 4 with the full skeleton; Top K is now on its strongest hint (A/B/C choices) at day 5.
- **Spring (history, banking weak spots):** adding handlers without checking defaults (2 Nov), path vs query binding (16 Nov), singleton shared state (20 Nov).

#### 🐢 Where he's lagging

- 🔴 REVISION_REQUIRED: none open · ⛔ BLOCKED: none.
- **Carried work:** Top K open 6 days (rule: never more than 2) and it gates the next problem; `Buggy07` untouched since 1 Dec (`Buggy08` waits); Task 1.1 carried since 24 Nov (0/2); write-ups Q1–Q10 open.
- **No activity:** 8 straight quiet days (28 Nov – 5 Dec, to 2 PM IST). Chat on 29–30 Nov went to Drill Arena design, not the three tracks.
- **Records:** Lumi's push approvals expired on 30 Nov, 1 Dec and 4 Dec (×2), so Friday's Day 43 plan never reached the repo.
- **Gap to plan:** 0 of ~5 planned problems, 0 of 2 buggy rounds, 0 of ~5 banking steps, 0 of 12 redo slots.

#### 🛠️ Improvements for next week

1. **One 20-minute item a day, Top K first.** Plans of ~110 min produced 0 pushes in 8 days. Shrink the daily ask to Top K's two letter choices + push (even red), then one item per day. Time split while restarting: 🧩 20 min → 🏦 15 min → stop; buggy and redos wait until Top K is ✅.
2. **Redos: one 10-minute pseudocode-only cold attempt of `AsteroidCollision`.** It has been due 35 days and every redo since 16 Nov was copied. A 3–5 line plain-English attempt from a blank file, graded in chat, rebuilds cold recall without the 25-minute barrier.
3. **Banking: close Task 1.1 step 1a in chat.** Q4–Q7 were ✅ on 27 Nov, so the five A/B picks with a "because" are the closest win; then `auth.users` + index on the weekend, when there's more time.

## 📝 Log, December 2026

| Date | Week/Day | Done | Notes |
|------|----------|------|-------|
| 1 Dec 2026 | W6 D40 | 🌅 Day 40 morning session: no student commits since `a7ba6d5` (27 Nov); Top K carried (day 2 of 2, guiding questions G1-G5 + partial skeleton); 🐞 **`Buggy07SmsFromPool`** handed out (Tue round, Arrays & Hashing, 22 tests verified against a correct version, 12/22 as shipped); 🏦 Task 1.1 carried (day 8, step 1 only + decision frame); redos Asteroid + LargestRect due | Scratch clone at `f36d549`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; `TopKFrequentElementsTest` 27/27 vs reference (not pushed). Day 39 Q7-Q8 write-ups moved to Pending. Housekeeping: `tasks/day35.md` → `archive/tasks/day35.md`, links re-pointed; this file started. No new mistakes; count stays 11 of 45-50 · [day40.md](../tasks/day40.md) |
| 1 Dec 2026 | W6 D40 | 🌙 Evening review: nothing new from Prashant (4th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change); cold recall stays 🔴 (pack in day38/day39). Tonight: Asteroid → Buggy07 → Top K → Task 1.1 step 1 · [day40.md](../tasks/day40.md#-evening-filled-by-the-evening-review) |
| 2 Dec 2026 | W6 D41 | 🌅 Day 41 morning session: no student commits since `a7ba6d5` (27 Nov), no 1 Dec 10 PM check; Top K carried (day 3, near-full skeleton, 4 blanks); 🐞 `Buggy07` carried into the Wed slot; 🏦 Task 1.1 carried (day 9, step 1 as 1a + 1b); redos Asteroid + LargestRect due again | Scratch clone at `299b453`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; `TopKFrequentElementsTest` 27/27 vs reference and vs the filled skeleton (neither pushed). Redo queue moved one day (Tue 1 pair missed, not failed); last graduation Fri 5 Feb 2027. Housekeeping: `tasks/day36.md` → `archive/tasks/day36.md`, links re-pointed. No new mistakes; count stays 11 of 45-50 (ceiling ~44 at one a weekday) · [day41.md](../tasks/day41.md) |
| 2 Dec 2026 | W6 D41 | 🌙 Evening review: nothing new from Prashant (5th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change), Asteroid + LargestRect moved to Thu 3 Dec, later queue one day later (last graduation Sat 6 Feb 2027). Count stays 11 of 45-50. Tomorrow: Top K pseudocode first → Task 1.1 step 1 → Buggy07 → 2 redos · [day41.md](../tasks/day41.md#-evening-filled-by-the-evening-review) |
| 3 Dec 2026 | W6 D42 | 🌅 Day 42 morning session: no student commits since `a7ba6d5` (27 Nov), 6th quiet day; Top K carried (day 4, full skeleton, 2 condition blanks); 🐞 `Buggy07` in the Thu slot (no new round); 🏦 Task 1.1 carried (day 10, decisions as A/B choices); redos Asteroid + LargestRect due | Scratch clone at `a0143ef`: `mvn test` 807/807 green; `-Popen` 113 run / 101 red; day-4 skeleton filled 27/27 (not pushed). Redo dates unchanged (moved at the 2 Dec evening review). Housekeeping: `tasks/day37.md` → `archive/tasks/day37.md`, links re-pointed. No new mistakes; count stays 11 of 45-50 (ceiling ~43 at one a weekday) · [day42.md](../tasks/day42.md) |
| 3 Dec 2026 | W6 D42 | 🌙 Evening review: nothing new from Prashant (6th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change), Asteroid + LargestRect moved to Fri 4 Dec, later queue one day later (last graduation Sun 7 Feb 2027). Cold recall stays 🔴 (compact pack in day42 evening). Count stays 11 of 45-50 (ceiling ~42). Tomorrow: Top K blanks first → Buggy07 → Task 1.1 step 1 → 2 redos · [day42.md](../tasks/day42.md#-evening-filled-by-the-evening-review) |
| 5 Dec 2026 | W6 D43 | 🌅 Day 43 morning session (Sat; Friday's Day 43 never landed, so this is Day 43): no student commits since `a7ba6d5` (27 Nov), 8th quiet day; Top K carried (same skeleton, blanks as A/B/C choices); 🐞 `Buggy07` carried (Sat, no new round); 🏦 Task 1.1 carried; redos Asteroid + LargestRect (missed 4 Dec) | Scratch clone at `2cf4556`, JDK 21.0.13: `mvn test` 807/807 green; `-Popen` 113 / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22); banking `-DskipITs verify` ✅, ITs not run (no Docker); Top K correct letters re-verified 27/27 in a throwaway copy. Redo queue moved one day (last graduation Mon 8 Feb 2027). Housekeeping: `tasks/day38.md` → `archive/tasks/day38.md`, links re-pointed. No new mistakes; count stays 11 of 45-50 (ceiling ~41) |
| 5 Dec 2026 | W6 D43 | 🌙 Evening review: nothing new from Prashant (9th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change), Asteroid + LargestRect overdue, schedule dates left for the next session. Count stays 11 of 45-50 (ceiling ~41). Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices · [day43.md](../tasks/day43.md#-evening-filled-by-the-evening-review) |
| 5 Dec 2026 | W6 D43 | 🌒 10 PM check: no student commits after the evening review (tip `b53da25`), no chat answers; 9th quiet day | Nothing to test; `open-stubs.txt`/PROBLEMS/TASKS unchanged, scores stay — (unscored). Redos Asteroid + LargestRect missed again (not failed, no gap change) → Sun 6 Dec, later queue one day later (last graduation Tue 9 Feb 2027). No new mistakes; count stays 11 of 45-50. Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices · [day43.md](../tasks/day43.md#-end-of-day-filled-by-the-10-pm-check) |
| 6 Dec 2026 | W6 D44 | 🌅 Day 44 morning session (Sun): no student commits after the Day 43 10 PM check (tip `060df0b`), no chat answers, 10th quiet day; weekly-review restart plan applied (~45 min): Top K first (same A/B/C skeleton), 🏦 Task 1.1 step 1a only, 🔁 Asteroid as 10-min pseudocode only; `Buggy07` + LargestRect optional; no new problem or round (Sunday) | Suites not re-run (no code change since the 5 Dec evening fresh clone: 807/807 green, `-Popen` 101 red). `redo-schedule.md` unchanged (Sun 6 Dec pair set at the 10 PM check). Housekeeping: `tasks/day39.md` → `archive/tasks/day39.md`, links re-pointed; stale `tasks/day38.md` copy removed (already archived). No new mistakes; count stays 11 of 45-50 (ceiling ~41) · [day44.md](../tasks/day44.md) |
| 6 Dec 2026 | W6 D44 | 🌙 Evening review: nothing new from Prashant (10th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as morning; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos not graded (no gap change). Count stays 11 of 45-50. Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices · [day44.md](../tasks/day44.md#-evening-filled-by-the-evening-review) |
| 6 Dec 2026 | W6 D44 | 🌒 10 PM check: no student commits after the evening review (tip `1d43f57`), no chat answers; 10th quiet day | Nothing to test; `open-stubs.txt`/PROBLEMS/TASKS unchanged, scores stay — (unscored). Redos Asteroid + LargestRect missed again (not failed, no gap change) → Mon 7 Dec, later queue one day later (last graduation Wed 10 Feb 2027). No new mistakes; count stays 11 of 45-50. Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices · [day44.md](../tasks/day44.md#-end-of-day-filled-by-the-10-pm-check) |
| 6 Dec 2026 | W6 D44 | 📐 Sunday plan refresh (real data) | DSA **11 of 45-50** verified, 0 new in the last 10 days (last student code `a7ba6d5`, 27 Nov); 34-39 still needed in 40 days to 15 Jan (~1/day), ceiling ~40 if one problem lands every DSA day from Mon 7 Dec. 🏦 Module 1: **0 of 8** tasks closed (1.1 🟡, 0/2). 🔁 18 problems on the ladder, ~82 redos queued from 7 Dec (max 2/day), last graduation Wed 10 Feb 2027. **Summary:** the 45-50 target is out of reach at the current pace; the 45-min restart plan (Top K first) stands, and the target should be re-set once pushes resume. |
| 7 Dec 2026 | W7 D45 | 🌙 Evening review: nothing new from Prashant (11th quiet day, last student code `a7ba6d5` 27 Nov); all three tracks unscored | Same results as the 6 Dec runs; nothing passed, `open-stubs.txt`/PROBLEMS/TASKS unchanged; redos Asteroid + LargestRect not attempted (no gap change), dates left for the 10 PM check. Cold recall stays 🔴 (pack in day42 evening). Count stays 11 of 45-50 (ceiling ~40). Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices → Asteroid pseudocode · [day45.md](../tasks/day45.md#-evening-filled-by-the-evening-review) |
| 7 Dec 2026 | W7 D45 | 🌒 10 PM check: no student commits after the evening review (tip `de00dd8`), no chat answers; 11th quiet day | Nothing to test; `open-stubs.txt`/PROBLEMS/TASKS unchanged, scores stay — (unscored). Redos Asteroid + LargestRect missed again (not failed, no gap change) → Tue 8 Dec, later queue one day later (last graduation Thu 11 Feb 2027). No new mistakes; count stays 11 of 45-50. Tomorrow: Top K first (20 min) → Task 1.1 step 1a choices · [day45.md](../tasks/day45.md#-end-of-day-filled-by-the-10-pm-check) |
