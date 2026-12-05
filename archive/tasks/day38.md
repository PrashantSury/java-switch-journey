# Day 38 · Sun 29 Nov · ~110 min (+15 buffer)

**Focus:** Sunday = no new problem, no buggy round: the two cold redos carried from Sat (Asteroid first), the 🔴 cold-recall pack after it, 🏦 Task 1.1 steps 1-2 only · **Done when:** both redos pushed (even red), `usernameIsUniqueIgnoringCase` green and pushed, Q1-Q7 answered in chat · Run `git pull` first · Stuck 15 min → ask Lumi.

## ✅ Today

| # | Track | Item | File | Tests | Time | Status |
|---|---|---|---|---|---|---|
| 1 | 🔁 | `AsteroidCollisionRedoNov17`, cold, 25-min timer · **do this first** | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | 0/28 | 25 | ⬜ |
| 2 | 🧩 | 🔴 Cold-recall pack (carried, review only): Q1 cases + Q2 debug snippet, **after row 1 is pushed** | this file, item 1 | Q1-Q2 | 15 | ⬜ |
| 3 | 🏦 | Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 6): **steps 1-2 only** (`auth.users` + test 2) | `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` | 0/2 | 30 | 🟡 |
| 4 | 🔁 | `Day04LargestRectangleRedoNov28`, cold, 30-min timer | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | 0/36 | 30 | ⬜ |
| 5 | 🐞 | Buggy slot (Sun, no round): open write-ups Q6 (Day06 loop bound) + Q7 (Two Sum `put`) | chat | Q6-Q7 | 10 | ⬜ |

> Short on time: row 1 only (Asteroid cold, 25 min) → push even if red. Due since 1 Nov; it is the one thing that moves the 🔴 cold-recall weak spot.

## 🔎 Since yesterday

| Item | Result | Status |
|---|---|---|
| Student commits on Sat 28 Nov | none (last student code `a7ba6d5`, 27 Nov 9:33 PM IST); tip `e5b2b60` = 10 PM check | — |
| `AsteroidCollisionRedoNov17` | still the blank stub, 0/28 → missed, not failed → row 1 today | ⬜ |
| `Day04LargestRectangleRedoNov28` | still the blank stub, 0/36 → row 4 today | ⬜ |
| Day 37 Q1-Q7 (chat) | none on record → carried as today's Q1-Q7 | ⬜ |
| 🏦 Task 1.1 code (V2 + `AuthSchemaIT`) | not pushed; Q4-Q7 concepts ✅ 27 Nov | 🟡 |

<details><summary>📖 Review details</summary>

| Check (~6:15 AM IST, JDK 21.0.13, scratch folder, no repo checkout) | Result |
|---|---|
| Commits after the Day 37 10 PM check (`e5b2b60`) | none |
| `AsteroidCollisionContract` via `AsteroidCollisionRedoNov17Test` + reference (not pushed) | ✅ 28/28 → the redo test is sound |
| `Day04LargestRectangleContract` via `Day04LargestRectangleRedoNov28Test` + reference (not pushed) | ✅ 36/36 → the redo test is sound |
| Both redo stubs in the repo | unchanged (`throw new UnsupportedOperationException("TODO")`) → 0/28, 0/36 |
| Root `mvn test` | not re-run (no repo code changed since the 807/807 green run on `5fb734a`) |
| Banking | only `V1` in `db/migration`; `AuthSchemaIT` still the 2 `fail("TODO")` stubs |
| Cosmetic fixes | none needed (no new student code) |
| Redo queue | Sat pair missed → today; every later slot moved one day (Day01 + Day00 now Mon 30, CarFleet + GroupAnagrams Mon 7 Dec) |

</details>

## 1. 🧩 Cold-recall pack (carried, weekend review, ~15 min)

- **Goal:** prove the Asteroid pattern lives in your head, not in the file: name the 3 cases, then find a planted bug.
- **When:** **after** redo 1 is pushed. The snippet below is almost the whole algorithm; reading it first turns the redo into a copy.
- **Do:** Q1 (3 cases, 5 min) → Q2 (failing input, expected vs actual, smallest fix, 10 min). Answer in chat.
- **Done when:** Q1 names all three cases with what happens to the stack top and to the incoming asteroid; Q2 gives one failing input and a one-line fix.
- **Hint rule:** stuck 15 min → ask Lumi.

<details><summary>📖 Note and the debugging snippet (open after redo 1)</summary>

**Why it matters.** A redo checks memory of the *pattern*, not of the file. A copied green test is zero signal and repeats the gap; a red cold attempt tells us exactly what to fix. Three redos were copied (ScoreOf, RemoveK, CarFleet) and Asteroid has been skipped since 1 Nov: that is the 🔴 weak spot.

**The pattern in one line.** Stack of survivors; a collision is only possible when the top moves right (`> 0`) and the incoming one moves left (`< 0`).

**Small example with output.** Survivors stack after each asteroid of `[10, 2, -5]`:

| Incoming | Stack before | What happens | Stack after |
|---|---|---|---|
| `10` | `[]` | moves right, nothing to hit | `[10]` |
| `2` | `[10]` | same direction | `[10, 2]` |
| `-5` | `[10, 2]` | ? (Q1 case) then ? (Q1 case) | `[10]` |

Output: `[10]`.

| Top vs incoming size | Stack | Incoming |
|---|---|---|
| ? | ? | ? |
| ? | ? | ? |
| ? | ? | ? |

(Fill the 3 rows in Q1.)

**Debugging snippet** (one planted bug, never told where):

```java
for (int a : asteroids) {
    boolean alive = true;
    while (alive && !stack.isEmpty() && stack.peek() > 0 && a < 0) {
        if (stack.peek() < -a) stack.pop();
        else if (stack.peek() == -a) stack.pop();
        else alive = false;
    }
    if (alive) stack.push(a);
}
```

**Gotchas.** Same direction never collides · a left-mover with an empty stack (or a left-moving top) just gets pushed · the spec allows `Integer.MIN_VALUE`.

**Checks**
1. `[-2, -1, 1, 2]` returns? A. `[]` · B. `[-2, -1, 1, 2]` · C. `[1, 2]`
2. Why is the loop O(n) overall? A. each asteroid is pushed once and popped at most once · B. the stack never holds more than 2 · C. it is O(n²)

**Senior follow-up.** What does `-a` give for `Integer.MIN_VALUE`, and how would you compare sizes safely?

</details>

<details><summary>🔒 Open only after your attempt</summary>

- **Q1.** top smaller → pop it, incoming keeps going (loop again) · equal → pop it **and** incoming dies · top bigger → stack unchanged, incoming dies.
- **Q2.** `[5, -5]`: expected `[]`, the snippet returns `[-5]`. The equal branch pops but never kills the incoming asteroid. Fix: `else if (stack.peek() == -a) { stack.pop(); alive = false; }`.
- **Checks.** 1 B (left-movers on the left never meet right-movers on their right) · 2 A.
- **Follow-up.** `-Integer.MIN_VALUE` overflows back to `Integer.MIN_VALUE` (negative), so `peek() < -a` is false for every top. Compare as `long`: `(long) stack.peek() < -(long) a`.

</details>

## 2. 🏦 Banking: Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 6, ~30 min)

- **Goal:** today only steps 1-2: `V2__create_auth_tables.sql` with the decision comments + `auth.users` + the `lower(username)` index, then the body of test 2 (`usernameIsUniqueIgnoringCase`).
- **Files:** `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` (you create it) · `banking-app/src/test/java/com/prashant/banking/auth/AuthSchemaIT.java` (test 2 body is yours; test 1 stays red until step 4).
- **Run:** Docker Desktop running, then `AuthSchemaIT` from IntelliJ (or `mvn -f banking-app/pom.xml verify`).
- **Done when (today):** `usernameIsUniqueIgnoringCase` green + `BankingApplicationIT` 1/1 → **push**, even with test 1 still red. Task ✅ later at `AuthSchemaIT` 2/2.
- **First:** decision comments at the top of V2. No endpoint yet, so no method × outcomes grid row; from Task 1.5 fill the grid and ask "what does Spring already handle?" before adding any handler.
- **Interview:** why a unique index on `lower(username)`, and not an `existsByUsername` check in the service? (✅ 27 Nov; today's checks are Q4-Q5)

<details><summary>🪜 Day-6 stronger hint: plain-English skeleton (the SQL and Java stay yours)</summary>

| Step | Do (~min) | Check before moving on |
|---|---|---|
| 1 | V2: decision comments + `auth.users` + `ux_users_username_lower` (15). The teaching example below is ~80 % of `users`; you add the 4 `BaseEntity` columns | `BankingApplicationIT` still 1/1 (Flyway applied V2) |
| 2 | Test 2 body (15) | `usernameIsUniqueIgnoringCase` green → **push** |
| 3-4 | tomorrow: `roles`, `permissions`, the two join tables, test 1 | `AuthSchemaIT` 2/2 |

**V2 layout (headings only, fill each one):**

```sql
-- Decisions: tables · PK type · username rule · password column · BaseEntity columns
-- 1. auth.users  (5 own columns + 4 BaseEntity columns)
-- 2. unique index on lower(username)
-- (steps 3-4 later: roles, permissions, user_roles, role_permissions)
```

**Test 2 in 5 plain-English lines (turn each into one Java line):**

1. Build a `public_id` and a placeholder hash string (never a real password).
2. Insert `Teller01` with `jdbc.update("INSERT ... VALUES (?, ?, ...)", ...)`.
3. Assert that inserting `teller01` the same way throws (which assertion takes a lambda?).
4. The expected type is the Spring one from Q4, not the driver's.
5. Nothing else: Testcontainers gives a fresh DB each run, so no cleanup.

**Guiding questions:** which `BaseEntity` columns are `NOT NULL` and have no default, so your `INSERT` must supply them? Which `java.util` class makes a random `UUID`? If `created_at` has no default, what do you pass (hint: `Instant` → `TIMESTAMPTZ`)?

- **Keep V2 editable:** until 1.1 is ✅, run it only through Testcontainers (fresh DB each run). If V2 already ran on your local `5433` DB and you change it: `docker compose down -v`.

</details>

<details><summary>📖 Teaching (why it matters, concept, small example with output, gotchas, 2-3 checks)</summary>

**Why it matters.** Every rule later ("only the owner", "a checker approves") needs users and permissions. And Flyway checksums a migration once it has run, so the shape you pick today is the one you live with. You change it with a V3, never by editing V2.

**The concept.** Users get roles, roles get permissions (two join tables). The token will carry the **permissions**, because "may this user read accounts?" is about a permission, not a job title.

**Small example.** A case-insensitive unique username:

```sql
CREATE TABLE auth.users (
  id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  public_id     UUID         NOT NULL UNIQUE,
  username      VARCHAR(50)  NOT NULL,
  password_hash VARCHAR(100) NOT NULL,
  enabled       BOOLEAN      NOT NULL DEFAULT TRUE
  -- + the BaseEntity columns: created_at, updated_at, created_by, version
);
CREATE UNIQUE INDEX ux_users_username_lower ON auth.users (lower(username));
```

| Insert | Result |
|---|---|
| `'Teller01'` | ✅ 1 row |
| `'teller01'` | ❌ `duplicate key value violates unique constraint "ux_users_username_lower"` |
| `'teller02'` | ✅ 1 row: `lower` differs |

Row 2 is out because `lower('teller01') = lower('Teller01')`. In `JdbcTemplate` that error arrives as `DuplicateKeyException`, which is what your second test expects.

**Gotchas**
- No password, hash or seed user in V2. Ever.
- `password_hash` holds a BCrypt string (60 chars), not the password.
- `ddl-auto=validate` will compare your Task 1.2 entities with this SQL, so names and types must match.
- If V2 already ran on your local DB and you change it: reset the dev DB or add V3.

**Checks (from TASKS.md, ✅ answered 27 Nov: B · B · B)**
1. Why not `UNIQUE (username)`? A. slower · B. `Teller01` and `teller01` would both get in · C. Postgres forbids it
2. Two requests register `teller01` at the same moment and both pass `existsByUsername`. What stops the second one? A. `@Transactional` · B. the unique index · C. nothing
3. V2 ran yesterday. Today you need a new column. A. edit V2 · B. add V3 · C. `ddl-auto=update`

</details>

<details><summary>🔒 Open only after your attempt</summary>

- **Q4 B.** Postgres raises SQLState `23505`; Spring's `SQLExceptionTranslator` (behind `JdbcTemplate`) turns it into `DuplicateKeyException`, a subclass of `DataIntegrityViolationException`. Asserting the Spring type keeps the test independent of the driver (`PSQLException` is the cause, not the thrown type).
- **Q5.** "Contains these five" still passes if a stray sixth table (a typo, a leftover) lands in `auth`; exact `Set` equality catches it, and order from `information_schema` is not guaranteed.
- **Guiding questions.** `created_at`, `updated_at`, `version` are `NOT NULL` (pass `Timestamp.from(Instant.now())` / `0L`, or give them DB defaults in V2: your call, write it in the decision comments) · `UUID.randomUUID()` · `assertThrows(DuplicateKeyException.class, () -> ...)`.

</details>

## 3. 🐞 Buggy slot: open write-ups (Sun, no round, ~10 min)

- **Goal:** close two open answers before the new week (Buggy07 comes Tue 1 Dec).
- **Q6:** Day06 Q10 in one line each: what the **original** `letter < 26` loop does on a length-4 string, and on a 30-char string whose unique code is at position 28.
- **Q7:** Two Sum: why `put` overwriting a duplicate value never breaks the one-pair answer, and what you would store for "all pairs".
- **Done when:** both answered in chat with the exact exception class and a concrete example.
- **Hint rule:** stuck 15 min → ask Lumi.

<details><summary>📖 One-line note for Q6</summary>

**Which object is indexed decides the exception.** `int[] count` out of range → `ArrayIndexOutOfBoundsException`; `String.charAt(i)` out of range → `StringIndexOutOfBoundsException`. Too-far bound (26 > length) = exception; too-short bound (26 < length) = no exception, a silent wrong answer.

```java
"abcd".charAt(4);   // java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4
int[] count = new int[26];
count[26]++;        // java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
```

**Check.** Both exceptions extend: A. `IllegalArgumentException` · B. `IndexOutOfBoundsException` · C. `IllegalStateException`

</details>

<details><summary>🔒 Open only after your attempt</summary>

- **Q6.** Length 4: the loop reaches `charAt(4)` → `StringIndexOutOfBoundsException`. 30 chars: the loop stops at 25, never reads 28, returns a wrong index (or -1) with no exception.
- **Q7.** The scan checks the map **before** `put`, so the first copy is always found by the second one (`[3,3]`, target 6 → `[0,1]`); later overwrites only move to a newer index the answer no longer needs. For all pairs: `Map<Integer, List<Integer>>` (value → every index) or a count map when only the number of pairs matters.
- **Check.** B.

</details>

## ❓ Questions to answer in chat

| # | For | Question (short; letters only for MCQs) |
|---|---|---|
| Q1 | 🧩 | Asteroid: the 3 cases when a left-mover meets a right-moving top (after redo 1) |
| Q2 | 🧩 | Debug snippet: one failing input (expected vs actual) + smallest fix |
| Q3 | 🔁 | LargestRect: why is the width `i` when the stack is empty after a pop? (after redo 2) |
| Q4 | 🏦 | Second `teller01` insert via `JdbcTemplate`: what is thrown? (A-C) |
| Q5 | 🏦 | Test 1: why exact `Set` equality and not "contains the five"? (1 line) |
| Q6 | 🐞 | Day06: original `< 26` loop on length 4, and position 28 of 30 (exact exception) |
| Q7 | 🧩 | Two Sum: why `put` overwriting duplicates never breaks it; what to store for all pairs |

<details><summary>📖 Full question text and options</summary>

1. In Asteroid Collision, a left-moving asteroid meets a right-moving stack top. Name the three size cases (top smaller / equal / bigger) and say what happens to the stack and to the incoming asteroid in each.
2. The debugging snippet in item 1 has one planted bug. Give one input that fails, the expected and the actual output, and the smallest fix.
3. In Largest Rectangle, after popping bar `h` at index `i`, the width is `i` if the stack is empty, else `i - stack.peek() - 1`. Explain the empty case geometrically: what does an empty stack say about every bar to the left of the popped one?
4. Your test inserts `Teller01`, then `teller01`, with `jdbc.update(...)`. The second call throws: A. `org.postgresql.util.PSQLException` directly · B. `DuplicateKeyException` (a `DataIntegrityViolationException`), translated by Spring from SQLState 23505 · C. nothing, it returns 0 rows
5. In `v2CreatesFiveAuthTables`, why compare the table names as an exact `Set` and not with "contains these five"?
6. Day06: in one line each, what does the **original** last loop (`letter < 26`) do (a) on a 4-character string, (b) on a 30-character string whose unique code is at position 28? Name the exact exception class.
7. Two Sum: why does `map.put(nums[i], i)` overwriting an earlier duplicate never break the single-pair answer? What would you store if the question asked for all pairs?

</details>

<details><summary>🔒 Q3 (open only after redo 2)</summary>

- **Q3.** The stack keeps, below each index, the nearest shorter bar on its left. Empty below the popped bar = no bar to its left is shorter than `h`, so the rectangle of height `h` stretches from index 0 to `i - 1`: width `i`.

</details>

## 🔁 Redos (cold, cap 2)

| # | Redo | Stub | Run | When | Done when | Status |
|---|---|---|---|---|---|---|
| 1 | `AsteroidCollision` (+1, due since 1 Nov) | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | `mvn test -Dtest=AsteroidCollisionRedoNov17Test` | morning, first | 28/28, cold | ⬜ 0/28 |
| 2 | `Day04LargestRectangle` (+1, due since 6 Nov; write the whole method) | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | `mvn test -Dtest=Day04LargestRectangleRedoNov28Test` | after item 2, or evening | 36/36, cold | ⬜ 0/36 |

- **Redo day reminder:** both are cold. Blank stubs, tests re-verified this morning; do not open `dsa/stack/AsteroidCollision.java`, `dailytests/Day04LargestRectangle.java` or old day files. A copy counts as not passed.
- Pattern line + time/space (each with a **because**) + 3-5 lines of plain-English pseudocode first, then 20-30 min on a timer. Push even if red: a red cold push is graded as data, not as a fail.
- Missed → Mon 30 becomes Asteroid + Day04 and every later pair moves one more day.

## 📌 Pending (after today's items)

- Task 1.1 steps 3-4 (`roles`, `permissions`, join tables, test 1) · 🏦 · 🟡 Mon 30 Nov
- Next new DSA problem (Arrays & Hashing 5 of 9) · 🧩 · ⬜ Mon 30 Nov
- `Buggy07` (Arrays & Hashing) · 🐞 · ⬜ Tue 1 Dec
- Frequency-counting pack: `firstRepeated` (15 min) + `int[26]` vs `HashMap` interview (5 min) · 🧩 · ⬜
- CarFleet single-pair follow-up; `ScoreOfParentheses` follow-ups · 🧩 · ⬜

## 🌙 Evening (filled by the evening review)

| Track | Score /10 | Evidence |
|---|---|---|
| 🧩 DSA | — (unscored) | No student commits today (only the 3 Lumi morning commits, 6:13 AM IST) and no chat answers on record: `AsteroidCollisionRedoNov17` 0/28, `Day04LargestRectangleRedoNov28` 0/36, Q1-Q3 + Q7 open; last score 8 (27 Nov) |
| 🏦 Banking | — (unscored) | Still only `V1` in `db/migration`; `AuthSchemaIT` 0/2 stubs; `verify -DskipITs` ✅, **integration tests not run** (no Docker on the review box); Q4-Q5 open |
| 🐞 Buggy | — (unscored) | Sun slot = write-ups Q6-Q7, neither answered; no round today (by plan); last score 8 (27 Nov) |

| Tonight (in order) | Tomorrow |
|---|---|
| 1. 🔁 `AsteroidCollisionRedoNov17` cold, 25-min timer: pattern line + time/space with a **because** + 3-5 pseudocode lines, then Java; push even if red · 2. 🧩 Q1-Q2 (only after the push) · 3. 🏦 Task 1.1 steps 1-2 (`auth.users` + test 2), push · 4. 🐞 Q6-Q7 in chat (~10 min) · (`Day04LargestRectangleRedoNov28` + Q3 only if energy is left) | Mon 30 (per plan): next new DSA problem (A&H 5 of 9) · 🏦 Task 1.1 steps 3-4 (or 1-2 if still open) · redos Day01 + Day00, or Asteroid + Day04 again if missed tonight (10 PM check decides) · any of Q1-Q7 still open |

<details><summary>📋 Review details (29 Nov, ~8 PM IST)</summary>

- **Today's commits (IST):** `0f22dd1`, `1786665`, `d96e20b` (all 6:13 AM, Day 38 morning session by Lumi). Last student code `a7ba6d5` (27 Nov 9:33 PM). No chat answers on record for Q1-Q7.
- **Fresh clone at `d96e20b`, JDK 21.0.13:** `mvn test` ✅ **807 run, 0 failures** (green, no break). `mvn test -Popen` ❌ 64 run / 64 red = `AsteroidCollisionRedoNov17` 0/28 · `Day04LargestRectangleRedoNov28` 0/36 (both still `TODO` stubs). Nothing passed → `open-stubs.txt`, PROBLEMS.md unchanged.
- **Banking:** no Docker → `mvn -f banking-app/pom.xml verify -DskipITs` ✅ BUILD SUCCESS (0 unit tests); **integration tests not run**. No new code to review; TASKS.md unchanged (1.1 🟡, day 6).
- **Topics:** 🟢 Strong: Stack patterns (originals all green), anagram key design, Flyway/unique-index concepts (Q4-Q7 of 27 Nov). 🟡 Moderate: frequency counting, spec guards, loop index vs string position (Q6 open). 🔴 Weak: cold recall (Asteroid redo due since 1 Nov, still 0/28; third day missed). ⬜ Pending: both redos, Task 1.1 steps 1-2, Q1-Q7. ⛔ Blocked: none.
- **Redos:** none attempted → none graded; no ladder step changed (the 10 PM check shifts the queue if still missed). No cosmetic fixes, no new mistakes logged (no new work).

</details>

<details><summary>🔴 Weak pack: cold recall (compact, reuses today's items)</summary>

- **Note:** a redo tests the *pattern*, not the file. Blank file, original closed, pattern line first; a red cold push is useful data, a copied green one is zero signal. 25 minutes red beats a fourth day of 0/28.
- **Conceptual:** Q1 (3 size cases when a left-mover meets a right-moving top).
- **Implementation:** `AsteroidCollisionRedoNov17` cold, 25 min, push even if red (no new file).
- **Debugging:** the planted-bug snippet in item 1 (open only after the push) → failing input, expected vs actual, one-line fix.

</details>

## 🌒 End of day (filled by the 10 PM check)

| Time (IST) | What changed | Result |
|---|---|---|
| 10:00 PM | No student pushes or chat answers since the evening review (tip `a7d1c40`, 8:13 PM IST); last student code still `a7ba6d5` (27 Nov, 9:33 PM IST). | Nothing new to verify; records unchanged (Asteroid redo 0/28, LargestRect redo 0/36, Task 1.1 🟡 day 6, Q1-Q7 open). Redo pair → Mon 30, queue moved one slot. Sunday plan projection refreshed in the archive. **Tomorrow's first task (Mon 30):** 🔁 `AsteroidCollisionRedoNov17` cold on a 25-min timer, push even if red. |

<details><summary>🧹 Coach notes (state, housekeeping)</summary>

- State ~6:15 AM IST: tip `e5b2b60` (Day 37 10 PM check); no student commits after `a7ba6d5` (27 Nov). Both redo contracts re-verified in a scratch folder against references that are not pushed: Asteroid 28/28, LargestRect 36/36. Root suite not re-run (no code change since 807/807 on `5fb734a`).
- Golden rule: Sunday → no new DSA problem, no `Buggy07`; DSA slot = carried 🔴 cold-recall pack; buggy slot = carried write-ups Q6-Q7. No new stubs, so `open-stubs.txt` unchanged.
- 🏦 Task 1.1 is on day 6, so today's scope is cut to steps 1-2 with a plain-English skeleton (stronger hint); stays 🟡 in `banking-app/TASKS.md`. No SQL, entity or test logic written for him.
- Redo queue: Sat pair missed (not failed, no gap changed) → today; every later slot moved one day in [redo-schedule.md](../../revision/redo-schedule.md); projection after 5 Dec to be rebuilt at the 10 PM check.
- Housekeeping: `tasks/day33.md` → `archive/tasks/day33.md` (last 5 kept: day34-38); its relative links and the links to it in `archive/progress-2026-11.md` and `tasks/day34.md` re-pointed.
- No new conceptual mistakes; nothing logged. Mon 30: mention the DSA count (11 of 45-50).
- Legend: 🧩 DSA · 🏦 Banking · 🐞 buggy slot · 🔁 redo · ⬜ `NOT_STARTED` · 🟡 `IN_PROGRESS` · ✅ `COMPLETED` · 🔴 `REVISION_REQUIRED` · ⛔ `BLOCKED`. Week 6, Day 38.

</details>
