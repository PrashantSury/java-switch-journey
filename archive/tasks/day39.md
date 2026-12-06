# Day 39 · Mon 30 Nov · ~125 min (+15 buffer)

**Focus:** new week, new problem: 🧩 Top K Frequent Elements (A&H 5 of 9) after the overdue Asteroid redo; 🏦 Task 1.1 steps 1-2 (day 7) · **Done when:** Asteroid redo pushed (even red), `TopKFrequentElementsTest` pushed with pseudocode first, `usernameIsUniqueIgnoringCase` green and pushed · Run `git pull` first · Stuck 15 min → ask Lumi.

## ✅ Today

| # | Track | Item | File | Tests | Time | Status |
|---|---|---|---|---|---|---|
| 1 | 🔁 | `AsteroidCollisionRedoNov17`, cold, 25-min timer · **do this first** | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | 0/28 | 25 | ⬜ |
| 2 | 🧩 | Top K Frequent Elements (LC 347, Arrays & Hashing 5 of 9) | `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` | 0/27 | 40 | ⬜ |
| 3 | 🏦 | Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 7): **steps 1-2 only** | `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` | 0/2 | 30 | 🟡 |
| 4 | 🐞 | Buggy slot (Mon, no round): open write-ups Q7 (Day06 loop bound) + Q8 (Two Sum `put`) | chat | Q7-Q8 | 10 | ⬜ |
| 5 | 🔁 | `Day04LargestRectangleRedoNov28`, cold, 30-min timer · evening, if energy is left | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | 0/36 | 30 | ⬜ |

> Short on time: row 1 only (Asteroid cold, 25 min) → push even if red. Due since 1 Nov; it is the one thing that moves the 🔴 cold-recall weak spot.

## 🔎 Since yesterday

| Item | Result | Status |
|---|---|---|
| Student commits on Sun 29 Nov | none (last student code `a7ba6d5`, 27 Nov 9:33 PM IST); tip `52f02b5` = 10 PM check | — |
| `AsteroidCollisionRedoNov17` | still the blank stub, 0/28 → missed, not failed → row 1 today | ⬜ |
| `Day04LargestRectangleRedoNov28` | still the blank stub, 0/36 → row 5 today | ⬜ |
| 🏦 Task 1.1 code (V2 + `AuthSchemaIT`) | not pushed (only `V1` in `db/migration`, both tests still `fail("TODO")`) | 🟡 |
| Day 38 Q1-Q7 (chat) | none on record → carried as today's Q4-Q8 (Q5 of day 38 waits for step 4) | ⬜ |
| 🧩 DSA count | **11 of 45-50** verified; no DSA problem open → new problem today | ✅ |

<details><summary>📖 Review details</summary>

| Check (~6:15 AM IST, JDK 21, fresh clone at `52f02b5`) | Result |
|---|---|
| Commits after the Day 38 10 PM check (`52f02b5`) | none |
| Root `mvn test` (with the new stub listed in `open-stubs.txt`) | ✅ **807 run, 0 failures** (green) |
| `mvn test -Popen` | 91 run / 91 red = `TopKFrequentElementsTest` 0/27 (new stub) · `AsteroidCollisionRedoNov17Test` 0/28 · `Day04LargestRectangleRedoNov28Test` 0/36 |
| `TopKFrequentElementsTest` against a reference solution (not pushed) | ✅ 27/27 → the new test is sound |
| Banking | only `V1` in `db/migration`; `AuthSchemaIT` still 2 `fail("TODO")` stubs; ITs not run (no Docker on the review box) |
| Cosmetic fixes | none needed (no new student code) |
| Redo queue | Mon 30 = Asteroid + Day04 (set by the 10 PM check); no gap changed |
| Pace | 11 verified, ~34 weekdays left to mid-Jan → one new problem **every** weekday reaches ~45; a missed day costs the target |

</details>

## 1. 🧩 Top K Frequent Elements (~40 min)

- **Goal:** count every value, then return the k values with the highest counts, **without sorting all n values**.
- **File:** `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` (`public int[] topKFrequent(int[] nums, int k)`)
- **Run:** `mvn test -Dtest=TopKFrequentElementsTest` (27 tests: normal, edge, failure, large)
- **Done when:** 27/27 on your pushed code, with 3-5 lines of pseudocode + brute force + pattern/time/space lines (each with a **because**) at the top.
- **Hint rule:** stuck 15 min → ask Lumi. Not done today → tomorrow comes with guiding answers + a partial skeleton.
- **Answer:** Q1-Q3 below.

<details><summary>📖 Spec and teaching</summary>

**Why it matters.** Step 1 is frequency counting, which you already did twice (Valid Anagram, Group Anagrams). Step 2 is new: pick the top k. "Top k of something" comes up constantly in backend work (top merchants, top error codes, hottest cache keys), and interviewers want to hear you pick between a sort, a heap of size k and buckets, and say why.

**The concept.** Count with a `HashMap<value, count>`. Then notice: a count is a number between 1 and n, so you never need a general sort to rank counts.

**Small example (step 1 only, sample data `[4, 4, -1, -1, -1, 7]`):**

```java
int[] nums = {4, 4, -1, -1, -1, 7};
Map<Integer, Integer> count = new HashMap<>();
for (int x : nums) count.merge(x, 1, Integer::sum);
System.out.println(count);
```

Actual output: `{-1=3, 4=2, 7=1}`

| Value | Count | In the answer for k = 1? | Why |
|---|---|---|---|
| `-1` | 3 | ✅ | highest count |
| `4` | 2 | ❌ | 2 < 3 |
| `7` | 1 | ❌ | lowest count |

**Worked examples**

| `nums` | `k` | Output (any order) | Why |
|---|---|---|---|
| `[1,1,1,2,2,3]` | 2 | `[1,2]` | counts 3, 2, 1 → the two biggest |
| `[1]` | 1 | `[1]` | one value |
| `[1,1,2,2,3]` | 1 | `[1]` or `[2]` | tie at the cut: either is fine, `3` never |
| `[1,1,2]` | 3 | `IllegalArgumentException` | only 2 distinct values |

**Rules the suite enforces**

| Input | Expected |
|---|---|
| `nums == null` | `IllegalArgumentException` |
| `k < 1` or `k >` number of **distinct** values (so `[]` always throws) | `IllegalArgumentException` |
| any `int` value (negatives, `0`, `Integer.MIN_VALUE`, `Integer.MAX_VALUE`) | counted like any other value |
| result | exactly k distinct values, any order; nothing left out has a higher count than something returned |
| caller's array | not modified |
| 200 000 values | within 2 s |

**Pattern and how to recognise it.** "Most / least frequent", "top k", "k-th largest" → count first (hash map), then select. Selection options: sort, heap of size k, or buckets indexed by count.

**Brute force.** Count, copy the entries into a list, sort by count descending, take the first k. Correct, but the sort costs O(d log d) for d distinct values; the follow-up is "can you beat O(n log n)?".

**Hint questions (answer them in your pseudocode)**
1. What is the biggest count any value can have in an array of length n? The smallest?
2. If counts are small whole numbers, could a count be an **array index**? What would each slot hold?
3. With a min-heap of size k, which entry do you throw away when the heap gets k + 1 entries?
4. Why can't you use `int[] count = new int[...]` indexed by the **value** here (look at the rules table)?

**Stub notes.** Write the pseudocode, brute force, pattern, time and space comments first. Validate `nums` before counting; validate `k` after counting (you need the distinct count). Return a new `int[k]`.

**Gotchas**
- A comparator written as `(p, q) -> q.getValue() - p.getValue()` works for counts (always positive) but overflows for arbitrary ints; say `Integer.compare` in an interview.
- `Integer.MIN_VALUE` as a value: never `Math.abs` or negate it, never use it as an index.
- Ties at the k-th place are legal; do not "fix" them with extra rules.

**Interview follow-ups.** Stream of values that never ends (keep a size-k heap) · k close to d (sort is fine) · memory if d is huge.

**Checks** (answer as Q2-Q3)
- Q2. The bucket array is sized `n + 1` because: A. hashing needs a spare slot · B. a count can be anything from 1 to n, and index n must exist · C. Java arrays start at 1
- Q3. Count + min-heap of size k costs: A. O(n log n) · B. O(n + d log k) · C. O(k log n)

</details>

<details><summary>🔒 Open only after your attempt</summary>

**Optimised: bucket by count, O(n).**

1. Count every value in a `HashMap` (d distinct values).
2. Check `1 <= k <= d`, else IAE.
3. `List<Integer>[] buckets = new List[n + 1]`; for each (value, count), add value to `buckets[count]`.
4. Walk `f` from n down to 1, copying values from `buckets[f]` into the result until k are taken.

**Dry run** `[1,1,1,2,2,3]`, k = 2: counts `{1=3, 2=2, 3=1}` → buckets `[_, [3], [2], [1], _, _, _]` → f = 6, 5, 4 empty · f = 3 takes `1` · f = 2 takes `2` → `[1, 2]`.

**Complexity.** Time O(n): counting touches each value once, filling buckets touches each distinct value once, and the walk visits n + 1 slots. Space O(n): the map and the buckets hold at most n entries. Heap version: O(n + d log k) time because each of d entries costs one log k push/pop; O(d + k) space.

**Answers.** Q1: sort entries by count, O(n + d log d) because counting is one pass and the sort compares d entries · Q2: **B** · Q3: **B** · Hint 4: values can be negative or up to `Integer.MAX_VALUE`, so a value-indexed array either throws `ArrayIndexOutOfBoundsException` or needs 4 billion slots.

</details>

## 2. 🏦 Banking: Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 7, ~30 min)

- **Goal:** today only steps 1-2: `V2__create_auth_tables.sql` with the decision comments + `auth.users` + the `lower(username)` index, then the body of test 2 (`usernameIsUniqueIgnoringCase`).
- **Files:** `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` (you create it) · `banking-app/src/test/java/com/prashant/banking/auth/AuthSchemaIT.java` (test 2 body is yours; test 1 stays red until step 4).
- **Run:** Docker Desktop running, then `AuthSchemaIT` from IntelliJ (or `mvn -f banking-app/pom.xml verify`).
- **Done when (today):** `usernameIsUniqueIgnoringCase` green + `BankingApplicationIT` 1/1 → **push**, even with test 1 still red. Task ✅ later at `AuthSchemaIT` 2/2.
- **First:** decision comments at the top of V2. No endpoint yet, so no method × outcomes grid row; from Task 1.5 fill the grid and ask "what does Spring already handle?" before adding any handler.
- **Interview:** why a unique index on `lower(username)`, and not an `existsByUsername` check in the service? (✅ 27 Nov; today's check is Q6)

<details><summary>🪜 Day-7 stronger hint: the column checklist + timer (the SQL and Java stay yours)</summary>

| Step | Do (~min) | Check before moving on |
|---|---|---|
| 1 | V2: decision comments + `auth.users` + `ux_users_username_lower` (15-min timer) | `BankingApplicationIT` still 1/1 (Flyway applied V2) |
| 2 | Test 2 body (15-min timer) | `usernameIsUniqueIgnoringCase` green → **push** |
| 3-4 | next session: `roles`, `permissions`, the two join tables, test 1 | `AuthSchemaIT` 2/2 |

**`auth.users` column checklist (tick each one as you type it; you choose the SQL types):**

| Column | From | Your decision to write in the comment |
|---|---|---|
| `id` | teaching example | PK type (identity `BIGINT` vs `UUID`) |
| `public_id` | teaching example | why expose this and not `id` |
| `username` | teaching example | length limit; case rule lives in the index |
| `password_hash` | teaching example | BCrypt string, never the password |
| `enabled` | teaching example | default |
| `created_at`, `updated_at` | `BaseEntity` (project-architecture.md: `TIMESTAMPTZ`) | `NOT NULL`? DB default or set by JPA auditing? |
| `created_by` | `BaseEntity` (`VARCHAR(100)`) | nullable for system rows? |
| `version` | `BaseEntity` (`BIGINT`, `@Version`) | start value |

**Test 2 in 5 plain-English lines (turn each into one Java line):**

1. Build a `public_id` and a placeholder hash string (never a real password).
2. Insert `Teller01` with `jdbc.update("INSERT ... VALUES (?, ?, ...)", ...)`.
3. Assert that inserting `teller01` the same way throws (which assertion takes a lambda?).
4. The expected type is the Spring one from Q6, not the driver's.
5. Nothing else: Testcontainers gives a fresh DB each run, so no cleanup.

- **Stuck after 15 min on either step:** paste your V2 or your test in chat; Lumi reviews it line by line (Lumi will not write it).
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

- **Q6 B.** Postgres raises SQLState `23505`; Spring's `SQLExceptionTranslator` (behind `JdbcTemplate`) turns it into `DuplicateKeyException`, a subclass of `DataIntegrityViolationException`. Asserting the Spring type keeps the test independent of the driver (`PSQLException` is the cause, not the thrown type).
- **Checklist.** `created_at`, `updated_at`, `version` are `NOT NULL` in `BaseEntity` (pass `Timestamp.from(Instant.now())` / `0L` in the test, or give them DB defaults in V2: your call, write it in the decision comments) · `UUID.randomUUID()` · `assertThrows(DuplicateKeyException.class, () -> ...)`.

</details>

## 3. 🐞 Buggy slot: open write-ups (Mon, no round, ~10 min)

- **Goal:** close the two write-ups open since Sat (Buggy07, Arrays & Hashing, comes Tue 1 Dec).
- **Q7:** Day06 Q10 in one line each: what the **original** `letter < 26` loop does on a length-4 string, and on a 30-char string whose unique code is at position 28.
- **Q8:** Two Sum: why `put` overwriting a duplicate value never breaks the one-pair answer, and what you would store for "all pairs".
- **Done when:** both answered in chat with the exact exception class and a concrete example.
- **Hint rule:** stuck 15 min → ask Lumi.

<details><summary>📖 One-line note for Q7</summary>

**Which object is indexed decides the exception.** `int[] count` out of range → `ArrayIndexOutOfBoundsException`; `String.charAt(i)` out of range → `StringIndexOutOfBoundsException`. Too-far bound (26 > length) = exception; too-short bound (26 < length) = no exception, a silent wrong answer.

```java
"abcd".charAt(4);   // java.lang.StringIndexOutOfBoundsException: Index 4 out of bounds for length 4
int[] count = new int[26];
count[26]++;        // java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
```

**Check.** Both exceptions extend: A. `IllegalArgumentException` · B. `IndexOutOfBoundsException` · C. `IllegalStateException`

</details>

<details><summary>🔒 Open only after your attempt</summary>

- **Q7.** Length 4: the loop reaches `charAt(4)` → `StringIndexOutOfBoundsException`. 30 chars: the loop stops at 25, never reads 28, returns a wrong index (or -1) with no exception.
- **Q8.** The scan checks the map **before** `put`, so the first copy is always found by the second one (`[3,3]`, target 6 → `[0,1]`); later overwrites only move to a newer index the answer no longer needs. For all pairs: `Map<Integer, List<Integer>>` (value → every index) or a count map when only the number of pairs matters.
- **Check.** B.

</details>

## ❓ Questions to answer in chat

| # | For | Question (short; letters only for MCQs) |
|---|---|---|
| Q1 | 🧩 | Top K: brute force and its cost, with a "because" (1 line) |
| Q2 | 🧩 | Why is the bucket array `n + 1` long? (A-C) |
| Q3 | 🧩 | Count + min-heap of size k: time? (A-C) |
| Q4 | 🔁 | Asteroid: the 3 cases when a left-mover meets a right-moving top (after redo 1) |
| Q5 | 🔁 | Asteroid debug snippet: one failing input (expected vs actual) + smallest fix (after redo 1) |
| Q6 | 🏦 | Second `teller01` insert via `JdbcTemplate`: what is thrown? (A-C) |
| Q7 | 🐞 | Day06: original `< 26` loop on length 4, and position 28 of 30 (exact exception) |
| Q8 | 🧩 | Two Sum: why `put` overwriting duplicates never breaks it; what to store for all pairs |
| Q9 | 🔁 | LargestRect: why is the width `i` when the stack is empty after a pop? (after redo 2) |

<details><summary>📖 Full question text and options</summary>

1. Top K Frequent Elements: describe the brute force in one line and give its time complexity with a "because" naming where the cost comes from.
2. The bucket array is sized `n + 1` because: A. hashing needs a spare slot · B. a count can be anything from 1 to n, and index n must exist · C. Java arrays start at 1
3. Counting, then keeping a min-heap of size k, costs: A. O(n log n) · B. O(n + d log k), d = distinct values · C. O(k log n)
4. In Asteroid Collision, a left-moving asteroid meets a right-moving stack top. Name the three size cases (top smaller / equal / bigger) and say what happens to the stack and to the incoming asteroid in each.
5. The debugging snippet below the 🔁 Redos table has one planted bug. Give one input that fails, the expected and the actual output, and the smallest fix.
6. Your test inserts `Teller01`, then `teller01`, with `jdbc.update(...)`. The second call throws: A. `org.postgresql.util.PSQLException` directly · B. `DuplicateKeyException` (a `DataIntegrityViolationException`), translated by Spring from SQLState 23505 · C. nothing, it returns 0 rows
7. Day06: in one line each, what does the **original** last loop (`letter < 26`) do (a) on a 4-character string, (b) on a 30-character string whose unique code is at position 28? Name the exact exception class.
8. Two Sum: why does `map.put(nums[i], i)` overwriting an earlier duplicate never break the single-pair answer? What would you store if the question asked for all pairs?
9. In Largest Rectangle, after popping bar `h` at index `i`, the width is `i` if the stack is empty, else `i - stack.peek() - 1`. Explain the empty case geometrically: what does an empty stack say about every bar to the left of the popped one?

</details>

<details><summary>🔒 Q9 (open only after redo 2)</summary>

- **Q9.** The stack keeps, below each index, the nearest shorter bar on its left. Empty below the popped bar = no bar to its left is shorter than `h`, so the rectangle of height `h` stretches from index 0 to `i - 1`: width `i`.

</details>

## 🔁 Redos (cold, cap 2)

| # | Redo | Stub | Run | When | Done when | Status |
|---|---|---|---|---|---|---|
| 1 | `AsteroidCollision` (+1, due since 1 Nov) | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | `mvn test -Dtest=AsteroidCollisionRedoNov17Test` | morning, first | 28/28, cold | ⬜ 0/28 |
| 2 | `Day04LargestRectangle` (+1, due since 6 Nov; write the whole method) | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | `mvn test -Dtest=Day04LargestRectangleRedoNov28Test` | evening | 36/36, cold | ⬜ 0/36 |

- **Cold means cold:** same blank stubs as Sat; do not open `dsa/stack/AsteroidCollision.java`, `dailytests/Day04LargestRectangle.java` or old day files. A copy counts as not passed.
- Pattern line + time/space (each with a **because**) + 3-5 lines of plain-English pseudocode first, then the timer. Push even if red: a red cold push is graded as data, not as a fail.
- Missed again → Tue 1 Dec becomes Asteroid + Day04 and every later pair moves one more day.

<details><summary>📖 Note and the debugging snippet (open after redo 1)</summary>

**Why it matters.** A redo checks memory of the *pattern*, not of the file. A copied green test is zero signal and repeats the gap; a red cold attempt tells us exactly what to fix. Three redos were copied (ScoreOf, RemoveK, CarFleet) and Asteroid has been skipped since 1 Nov: that is the 🔴 weak spot.

**The pattern in one line.** Stack of survivors; a collision is only possible when the top moves right (`> 0`) and the incoming one moves left (`< 0`).

**Small example with output.** Survivors stack after each asteroid of `[10, 2, -5]`:

| Incoming | Stack before | What happens | Stack after |
|---|---|---|---|
| `10` | `[]` | moves right, nothing to hit | `[10]` |
| `2` | `[10]` | same direction | `[10, 2]` |
| `-5` | `[10, 2]` | ? (Q4 case) then ? (Q4 case) | `[10]` |

Output: `[10]`.

| Top vs incoming size | Stack | Incoming |
|---|---|---|
| ? | ? | ? |
| ? | ? | ? |
| ? | ? | ? |

(Fill the 3 rows in Q4.)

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

<details><summary>🔒 Q4-Q5 (open only after redo 1)</summary>

- **Q4.** top smaller → pop it, incoming keeps going (loop again) · equal → pop it **and** incoming dies · top bigger → stack unchanged, incoming dies.
- **Q5.** `[5, -5]`: expected `[]`, the snippet returns `[-5]`. The equal branch pops but never kills the incoming asteroid. Fix: `else if (stack.peek() == -a) { stack.pop(); alive = false; }`.
- **Checks.** 1 B (left-movers on the left never meet right-movers on their right) · 2 A.
- **Follow-up.** `-Integer.MIN_VALUE` overflows back to `Integer.MIN_VALUE` (negative), so `peek() < -a` is false for every top. Compare as `long`: `(long) stack.peek() < -(long) a`.

</details>

## 📌 Pending (after today's items)

- Task 1.1 steps 3-4 (`roles`, `permissions`, join tables, test 1) · 🏦 · 🟡 after steps 1-2
- `Buggy07` (Arrays & Hashing) · 🐞 · ⬜ Tue 1 Dec
- Day 38 Q5 (`AuthSchemaIT` exact `Set` equality) · 🏦 · ⬜ with step 4
- Frequency-counting pack: `firstRepeated` (15 min) + `int[26]` vs `HashMap` interview (5 min) · 🧩 · ⬜
- CarFleet single-pair follow-up; `ScoreOfParentheses` follow-ups · 🧩 · ⬜

## 🌙 Evening (filled by the evening review)

| Track | Score /10 | Evidence |
|---|---|---|
| 🧩 DSA | — (unscored) | No student commits today (only the 3 Lumi morning commits, ~6:20 AM IST) and no chat answers on record: `TopKFrequentElements` 0/27, `AsteroidCollisionRedoNov17` 0/28, `Day04LargestRectangleRedoNov28` 0/36, Q1-Q3 open; last score 8 (27 Nov) |
| 🏦 Banking | — (unscored) | Still only `V1` in `db/migration`; `AuthSchemaIT` 0/2 stubs; `verify -DskipITs` ✅, **integration tests not run** (no Docker on the review box) |
| 🐞 Buggy | — (unscored) | Mon slot = write-ups Q7-Q8, neither answered; no round today (by plan); last score 8 (27 Nov) |

| Tonight (in order) | Tomorrow |
|---|---|
| 1. 🔁 `AsteroidCollisionRedoNov17` cold, 25-min timer: pattern line + time/space with a **because** + 3-5 pseudocode lines, then Java; push even if red · 2. 🧩 Top K: pseudocode + brute force + pattern/time/space first, then code; push even if red · 3. 🏦 Task 1.1 steps 1-2 (`auth.users` + test 2), push · 4. 🐞 Q7-Q8 in chat (~10 min) · (`Day04LargestRectangleRedoNov28` only if energy is left) | Tue 1 Dec (per plan): 🐞 `Buggy07` (Arrays & Hashing) · 🧩 Top K day 2 (guiding answers + partial skeleton) if not green tonight · 🏦 Task 1.1 steps 3-4 (or 1-2 if still open) · redos per the 10 PM check (Day01 + Day00, or Asteroid + Day04 again if missed) |

<details><summary>📋 Review details (30 Nov, ~8 PM IST)</summary>

- **Today's commits (IST):** `76fa659`, `f854a40`, `125c21b` (all ~6:20 AM, Day 39 morning session by Lumi). Last student code `a7ba6d5` (27 Nov 9:33 PM). No chat answers on record for Q1-Q8 (today's chat was about the quiz app, not this repo).
- **Fresh clone at `125c21b`, JDK 21.0.13:** `mvn test` ✅ **807 run, 0 failures** (green, no break). `mvn test -Popen` ❌ 91 run / 91 red = `TopKFrequentElementsTest` 0/27 · `AsteroidCollisionRedoNov17Test` 0/28 · `Day04LargestRectangleRedoNov28Test` 0/36 (all still `TODO` stubs). Nothing passed → `open-stubs.txt`, PROBLEMS.md unchanged.
- **Banking:** no Docker → `mvn -f banking-app/pom.xml -DskipITs verify` ✅ BUILD SUCCESS; **integration tests not run**. No new code to review; TASKS.md unchanged (1.1 🟡, day 7).
- **Topics:** 🟢 Strong: Stack patterns (originals all green), anagram key design, Flyway/unique-index concepts (27 Nov). 🟡 Moderate: frequency counting, spec guards, loop index vs string position (Q7 open). 🔴 Weak: cold recall (Asteroid redo due since 1 Nov, still 0/28; fourth day missed). ⬜ Pending: Top K, both redos, Task 1.1 steps 1-2, Q1-Q8. ⛔ Blocked: none.
- **Redos:** none attempted → none graded; no ladder step changed (the 10 PM check shifts the queue if still missed). No cosmetic fixes, no new mistakes logged (no new work).
- **Note:** three days in a row with no student commits (28-30 Nov). The DSA pace needs a new problem every weekday; one 25-minute red push tonight is worth more than a perfect plan tomorrow.

</details>

<details><summary>🔴 Weak pack: cold recall (compact, reuses today's items)</summary>

- **Note:** a redo tests the *pattern*, not the file. Blank file, original closed, pattern line first; a red cold push is useful data, a copied green one is zero signal.
- **Conceptual:** in one sentence each, the 3 cases when a left-moving asteroid meets a right-moving stack top (smaller, equal, bigger) and what happens to the stack.
- **Implementation:** `AsteroidCollisionRedoNov17` cold, 25 min, push even if red (no new file).
- **Debugging:** after the push, find the input that breaks this loop and fix it: `while (!st.isEmpty() && st.peek() > 0 && a < 0 && st.peek() < -a) st.pop(); st.push(a);` (hint: equal sizes, and a left-mover that loses).

</details>

## 🌒 End of day (filled by the 10 PM check)

| Time (IST) | What changed | Result |
|---|---|---|
| 10:00 PM | No student pushes or chat answers since the evening review; last student code still `a7ba6d5` (27 Nov, 9:33 PM IST). Evening-review records pushed together with this check. | Nothing new to verify; records unchanged (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Task 1.1 🟡 day 7, Q1-Q8 open). Redo pair → Tue 1 Dec, queue moved one slot. Third day with no activity → offered to slow the pace. **Tomorrow's first task (Tue 1 Dec):** 🔁 `AsteroidCollisionRedoNov17` cold on a 25-min timer, push even if red. |

<details><summary>🧹 Coach notes (state, housekeeping)</summary>

- State ~6:15 AM IST: tip `52f02b5` (Day 38 10 PM check); no student commits after `a7ba6d5` (27 Nov). Fresh clone: `mvn test` 807/807 green; `-Popen` 91/91 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36). Redo contracts not re-run today (unchanged since the Day 38 check: 28/28 and 36/36 against references).
- Golden rule: no DSA problem open (GroupAnagrams ✅ 27 Nov) → new problem **Top K Frequent Elements** (A&H 5 of 9). Stub + 27-test class, verified 27/27 against a reference that is not pushed; `**/dsa/arrayshashing/TopKFrequentElementsTest.java` added to `open-stubs.txt`; row added to PROBLEMS.md and PROGRESS.md (⬜).
- 🏦 Task 1.1 not done → carried (day 7), not 1.2; stronger hint = column checklist + two 15-min timers + "paste it for a line-by-line review". Stays 🟡 in `banking-app/TASKS.md` (no change). No SQL, entity or test logic written for him.
- Monday buggy slot = open write-ups (Q7-Q8); `Buggy07` planned Tue 1 Dec on Arrays & Hashing.
- Redo queue unchanged (the 10 PM check already moved the pair to today); `redo-schedule.md` not edited.
- Housekeeping: `tasks/day34.md` → `archive/tasks/day34.md` (last 5 kept: day35-39); its relative links and the links to it in `archive/progress-2026-11.md` re-pointed.
- Monday count: **11 of 45-50** verified. No new conceptual mistakes; nothing logged.
- Legend: 🧩 DSA · 🏦 Banking · 🐞 buggy slot · 🔁 redo · ⬜ `NOT_STARTED` · 🟡 `IN_PROGRESS` · ✅ `COMPLETED` · 🔴 `REVISION_REQUIRED` · ⛔ `BLOCKED`. Week 7, Day 39.

</details>
