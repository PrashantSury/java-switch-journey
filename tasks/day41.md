# Day 41 · Wed 2 Dec · ~130 min (+15 buffer)

**Focus:** restart after 5 quiet days: one red push beats a perfect plan · 🧩 Top K closes today (day 3, near-full skeleton; no new problem until it is green) · 🐞 finish the open `Buggy07` (Wed slot) · 🏦 Task 1.1 step 1 as 1a + 1b · 🔁 Asteroid cold first · **Done when:** Asteroid redo pushed (even red), `TopKFrequentElementsTest` 27/27, `Buggy07SmsFromPoolTest` 22/22, V2 with `auth.users` pushed · Run `git pull` first · Stuck 15 min → ask Lumi.

## ✅ Today

| # | Track | Item | File | Tests | Time | Status |
|---|---|---|---|---|---|---|
| 1 | 🔁 | `AsteroidCollisionRedoNov17`, cold, 25-min timer · **do this first** | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | 0/28 | 25 | ⬜ |
| 2 | 🧩 | Top K Frequent Elements (carried, **day 3**: near-full skeleton, 4 blanks) | `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` | 0/27 | 40 | ⬜ |
| 3 | 🏦 | Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 9): **step 1 = 1a + 1b** | `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` | 0/2 | 20 | 🟡 |
| 4 | 🐞 | `Buggy07SmsFromPool` (carried from Tue; Wed buggy slot) | `src/main/java/com/prashant/dailytests/Buggy07SmsFromPool.java` | 12/22 | 15 | ⬜ |
| 5 | 🔁 | `Day04LargestRectangleRedoNov28`, cold, 30-min timer · evening, if energy is left | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | 0/36 | 30 | ⬜ |

> Short on time: row 2 only: fill Top K's 4 blanks (15 min) → push even if red. It is the item blocking every new DSA problem.

## 🔎 Since yesterday

| Item | Result | Status |
|---|---|---|
| Student commits on Tue 1 Dec | none (last student code `a7ba6d5`, 27 Nov 9:33 PM IST); tip `299b453` = Day 40 evening review; no 10 PM check on record | — |
| `TopKFrequentElements` | still the stub, 0/27 → past the 2-day limit → day 3 with a near-full skeleton | ⬜ |
| `AsteroidCollisionRedoNov17` · `Day04LargestRectangleRedoNov28` | blank stubs, 0/28 · 0/36 → missed, not failed; due again today, queue moved one day | ⬜ |
| 🏦 Task 1.1 code | not pushed (only `V1`; `AuthSchemaIT` 2 × `fail("TODO")`) → day 9 | 🟡 |
| 🐞 `Buggy07SmsFromPool` | untouched, 12/22 → carried into today's buggy slot; Friday's round waits for it | ⬜ |
| Day 40 Q1-Q10 (chat) | none on record → carried as Q1-Q10 below | ⬜ |

<details><summary>📖 Review details</summary>

| Check (~6:15 AM IST, JDK 21.0.13, scratch clone on the review box at `299b453`) | Result |
|---|---|
| Commits after the Day 40 evening review | none |
| Root `mvn test` | ✅ **807 run, 0 failures** (green) |
| `mvn test -Popen` | 113 run / 101 red = TopK 0/27 · Asteroid redo 0/28 · LargestRect redo 0/36 · `Buggy07` 12/22 |
| `TopKFrequentElementsTest` against a reference, and the skeleton below with its blanks filled (neither pushed) | ✅ 27/27 both |
| Banking | only `V1` in `db/migration`; ITs not run (no Docker on the review box) |
| Cosmetic fixes | none needed (no new student code) |
| Pace | 11 verified; 33 weekdays left to Fri 15 Jan → at one problem a weekday the ceiling is ~44, so each carry-over day now costs one problem off the 45-50 target |

</details>

## 1. 🧩 Top K Frequent Elements (carried, day 3, ~40 min)

- **Goal:** count every value in a `HashMap`, then take the k values with the highest counts **without sorting all n values**.
- **File:** `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` (`public int[] topKFrequent(int[] nums, int k)`)
- **Run:** `mvn test -Dtest=TopKFrequentElementsTest` (27 tests: normal, edge, failure, large)
- **Done when:** 27/27 pushed, with 3-5 lines of pseudocode, brute force with its cost, and pattern / time / space lines that each say **because**.
- **Hint rule (day 3, past the limit):** the 🧱 skeleton is open from the start: copy it, fill the 4 blanks; stuck 15 min on a blank → ask Lumi.
- **Answer:** Q1-Q3 before the 🔒 block.

<details><summary>📖 Spec and teaching (recap + guiding questions, unchanged)</summary>

**Why it matters.** "Top k of something" (top merchants, hottest cache keys, noisiest error codes) is everyday backend work. Interviewers want the choice between sort, heap of size k and buckets, with the reason.

**Concept in one line.** A count is a whole number from 1 to n, so a count can be an **array index**: `buckets[count]` holds every value with that count; walk from the top down.

**Small example** (sample data `[4, 4, -1, -1, -1, 7]`, k = 2):

```java
int[] nums = {4, 4, -1, -1, -1, 7};
Map<Integer, Integer> count = new HashMap<>();
for (int x : nums) count.merge(x, 1, Integer::sum);
System.out.println(count);   // {-1=3, 4=2, 7=1}
```

| Bucket index (count) | Values in it | Taken for k = 2? | Why |
|---|---|---|---|
| 6, 5, 4 | empty | — | nothing has that count |
| 3 | `[-1]` | ✅ | highest count |
| 2 | `[4]` | ✅ | second highest; now k values taken, stop |
| 1 | `[7]` | ❌ | never reached |

**Rules the suite enforces**

| Input | Expected |
|---|---|
| `nums == null` | `IllegalArgumentException` |
| `k < 1` or `k >` number of **distinct** values (so `[]` always throws) | `IllegalArgumentException` |
| any `int` value (negatives, `0`, `Integer.MIN_VALUE`, `Integer.MAX_VALUE`) | counted like any other value |
| result | exactly k distinct values, any order; nothing left out has a higher count than something returned |
| caller's array | not modified |
| 200 000 values | within 2 s |

**Guiding questions (answer as comment lines, in order):**
- **G1.** Which one `Map` call adds 1 to `x`'s count, creating it at 1 when missing?
- **G2.** The two `k` checks: what is the smallest legal k, and what is the biggest (which number do you only know **after** counting)?
- **G3.** How long must `buckets` be so that `buckets[n]` exists (all n values equal)?
- **G4.** For each `(value, count)` entry, which bucket does `value` go into, and what do you do when that slot is still `null`?
- **G5.** Where does the walk start, which way does it move, and what two conditions stop it?

**Gotchas.** `new List[n + 1]` gives an "unchecked" warning, that's fine · never index an array by the **value** (negatives, `Integer.MAX_VALUE`) · ties at the k-th place are legal, don't add rules · don't sort or change `nums`.

**Brute force (you state the cost in Q1):** count, copy the entries to a list, sort by count descending, take the first k.

**Follow-ups (interview).** Endless stream of values (heap of size k) · k close to d (sort is fine) · memory when d is huge.

**Checks** (answer as Q2-Q3)
- Q2. The bucket array is sized `n + 1` because: A. hashing needs a spare slot · B. a count can be anything from 1 to n, and index n must exist · C. Java arrays start at 1
- Q3. Count + min-heap of size k costs: A. O(n log n) · B. O(n + d log k) · C. O(k log n)

</details>

<details><summary>🧱 Near-full skeleton (day 3: use it from the start; the 4 blanks are yours)</summary>

```java
public int[] topKFrequent(int[] nums, int k) {
    if (nums == null) throw new IllegalArgumentException("nums must not be null");
    Map<Integer, Integer> count = new HashMap<>();
    for (int x : nums) {
        count.merge(x, 1, Integer::sum);             // given (G1)
    }
    if (/* BLANK 1 */) throw new IllegalArgumentException("k out of range");

    @SuppressWarnings("unchecked")
    List<Integer>[] buckets = new List[nums.length + 1];   // given (G3)
    for (Map.Entry<Integer, Integer> e : count.entrySet()) {
        int c = e.getValue();
        // BLANK 2 (two lines)
    }

    int[] result = new int[k];
    int filled = 0;
    for (int f = nums.length; /* BLANK 3 */; f--) {
        if (buckets[f] == null) continue;
        for (int v : buckets[f]) {
            // BLANK 4 (two lines)
        }
    }
    return result;
}
```

| Blank | One question to answer before you type it |
|---|---|
| 1 | k is illegal when it is below what, or above which number you only know **after** the counting loop? |
| 2 | `buckets[c]` may still be `null`: what do you do first, then what goes into it? |
| 3 | The walk must stop at the lowest real count **or** when the result is full: which two conditions, joined how? |
| 4 | A bucket can hold more values than you still need: what do you check before writing `v`, and which variable moves? |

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

**Blank answers.** Blank 1 = G2 · Blank 2 = G4 · Blank 3 = `f >= 1 && filled < k` · Blank 4 = `if (filled == k) break;` then `result[filled++] = v;`.

**G answers.** G1 `count.merge(x, 1, Integer::sum)` · G2 `k < 1 || k > count.size()` · G3 `nums.length + 1` · G4 `buckets[c]` (`if (buckets[c] == null) buckets[c] = new ArrayList<>();`) · G5 start at `nums.length`, go down to 1, stop when `f < 1` or `filled == k`.

</details>

## 2. 🏦 Banking: Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, day 9, ~20 min)

- **Goal:** today **step 1 only**, split in two: **1a** the 5 decision comments (5 min), **1b** `auth.users` + `ux_users_username_lower` (15 min). Nothing else.
- **Files:** `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` (you create it).
- **Run:** after 1b only: Docker Desktop running → `BankingApplicationIT` from IntelliJ (Flyway applies V2 on start). No Docker today? Push the SQL anyway; Lumi reviews it line by line.
- **Done when (today):** V2 pushed; `BankingApplicationIT` 1/1 if Docker ran. Task ✅ later at `AuthSchemaIT` 2/2.
- **First:** no endpoint yet, so no method × outcomes grid row; from Task 1.5 fill the grid and ask "what does Spring already handle?" before adding any handler. Gotcha: don't boot the app between 1a and 1b: Flyway would apply a comments-only V2 and lock its checksum.
- **Interview:** why a unique index on `lower(username)`, and not an `existsByUsername` check in the service? (✅ 27 Nov; today's check is Q6)

<details><summary>🪜 Day-9 stronger hint: step 1 split into 1a + 1b, decision frame (the SQL stays yours)</summary>

| Step | Do (~min) | Check before moving on |
|---|---|---|
| 1a (today, 5 min) | only the 5 decision comments (frame below); **don't start the app yet** | each blank has a "because" |
| 1b (today, 15 min) | `CREATE TABLE auth.users` (checklist below) → the unique index | push; `BankingApplicationIT` 1/1 if Docker is up |
| 2 | test 2 body (`usernameIsUniqueIgnoringCase`) | green → push |
| 3-4 | `roles`, `permissions`, the two join tables, test 1 | `AuthSchemaIT` 2/2 |

**Decision frame: copy these 5 comment lines and fill each blank in your own words:**

```sql
-- Decision 1 (tables): ________
-- Decision 2 (PK type): ________ because ________
-- Decision 3 (case-insensitive username): ________
-- Decision 4 (password column): ________
-- Decision 5 (BaseEntity columns): ________
```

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

## 3. 🐞 Buggy07: SMS from an approved character pool (carried from Tue, ~15 min)

- **Goal:** the code compiles, some tests fail. Find and fix the bug(s) with the **smallest** changes; don't rewrite.
- **File:** `src/main/java/com/prashant/dailytests/Buggy07SmsFromPool.java` (`public boolean canBuild(String text, String pool)`)
- **Run:** `mvn test -Dtest=Buggy07SmsFromPoolTest` (22 tests; 12/22 now)
- **Done when:** 22/22 pushed, a one-line `symptom → cause` comment above each fix, Q7-Q9 answered. Friday's `Buggy08` waits for this one.
- **Hint rule:** first read **which** tests fail and group them by symptom; stuck 15 min → ask Lumi.

<details><summary>📖 Spec and teaching</summary>

**Why it matters.** Same shape as Ransom Note (LC 383): "can A be built from the parts of B?" shows up as inventory checks, quota checks and coupon pools. It is frequency counting with **decrements**, and the interview signal is boundary handling.

**Concept.** Count the pool once in a `HashMap<Character, Integer>`, then spend one unit per text character; the answer is `false` the moment a character has nothing left.

**Small example** (pool `"aab"`, text `"ab"`):

| Step | Char | Left in pool after the step | OK? |
|---|---|---|---|
| count pool | — | `{a=2, b=1}` | — |
| 1 | `a` | `{a=1, b=1}` | ✅ |
| 2 | `b` | `{a=1, b=0}` | ✅ → `true` |

**Rules (expected behaviour)**

| Input | Expected |
|---|---|
| `text == null` or `pool == null` | `IllegalArgumentException` |
| `""` text (any pool, even `""`) | `true` |
| each pool char | usable at most once |
| any `char` (space, digit, `₹`, `\u0000`, `\uFFFF`) | ordinary character, case-sensitive |
| 1 000 000 chars | within 1 s |

**Test groups**

| Group | Tests |
|---|---|
| Normal (7) | missing char · not enough copies · enough copies · order doesn't matter · spare chars · OTP alert · second copy missing at the end |
| Edge (11) | both empty · empty text · empty pool · single same char · same-length anagram · same-length non-anagram · text longer · last copy used mid-text · case-sensitive · non-ASCII + spaces · `\u0000`/`\uFFFF` |
| Failure (2) | `null` text · `null` pool |
| Large (2) | 1 000 000 equal · last char missing |

**How to work it (senior habit):** run the class, write the failing names in 2-3 symptom groups as a comment, explain each group's cause in one line, then make one minimal change per cause.

**Checks** (answer as Q8-Q9)
- Q8. Why a `HashMap<Character, Integer>` here and not `int[26]`? A. a map is faster · B. any `char` is allowed (`₹`, digits, uppercase), so `c - 'a'` could be negative or ≥ 26 → `ArrayIndexOutOfBoundsException` · C. a map keeps insertion order
- Q9. Time and space with n = text length, m = pool length, d = distinct pool chars: A. O(n · m) time, O(1) space · B. O(n + m) time, O(d) space · C. O(m log m) time, O(m) space

</details>

<details><summary>🔒 Open only after your attempt</summary>

- **Q8 B.** `int[26]` only works when the alphabet is fixed and known (`'a'-'z'`); with any `char` the array would need 65 536 slots or throw. A `HashMap` costs a bit more per lookup (boxing) but handles any key.
- **Q9 B.** One pass over the pool to count (m), one pass over the text with O(1) average map work per char (n); the map holds at most d keys.
- **Q7** (your symptom → cause lines) is graded in the evening review against the tests.

</details>

## ❓ Questions to answer in chat

- Same Q1-Q10 as Day 40 (none answered yet).

| # | For | Question (short; letters only for MCQs) |
|---|---|---|
| Q1 | 🧩 | Top K: brute force and its cost, with a "because" (1 line) |
| Q2 | 🧩 | Why is the bucket array `n + 1` long? (A-C) |
| Q3 | 🧩 | Count + min-heap of size k: time? (A-C) |
| Q4 | 🔁 | Asteroid: the 3 cases when a left-mover meets a right-moving top (after redo 1) |
| Q5 | 🔁 | Asteroid debug snippet: one failing input (expected vs actual) + smallest fix (after redo 1) |
| Q6 | 🏦 | Second `teller01` insert via `JdbcTemplate`: what is thrown? (A-C) |
| Q7 | 🐞 | Buggy07: one line per fix, symptom → cause (after 22/22) |
| Q8 | 🐞 | Buggy07: why `HashMap`, not `int[26]`? (A-C) |
| Q9 | 🐞 | Buggy07: time and space? (A-C) |
| Q10 | 🔁 | LargestRect: why is the width `i` when the stack is empty after a pop? (after redo 2) |

<details><summary>📖 Full question text and options</summary>

1. Top K Frequent Elements: describe the brute force in one line and give its time complexity with a "because" naming where the cost comes from.
2. The bucket array is sized `n + 1` because: A. hashing needs a spare slot · B. a count can be anything from 1 to n, and index n must exist · C. Java arrays start at 1
3. Counting, then keeping a min-heap of size k, costs: A. O(n log n) · B. O(n + d log k), d = distinct values · C. O(k log n)
4. In Asteroid Collision, a left-moving asteroid meets a right-moving stack top. Name the three size cases (top smaller / equal / bigger) and say what happens to the stack and to the incoming asteroid in each.
5. The debugging snippet below the 🔁 Redos table has one planted bug. Give one input that fails, the expected and the actual output, and the smallest fix.
6. Your test inserts `Teller01`, then `teller01`, with `jdbc.update(...)`. The second call throws: A. `org.postgresql.util.PSQLException` directly · B. `DuplicateKeyException` (a `DataIntegrityViolationException`), translated by Spring from SQLState 23505 · C. nothing, it returns 0 rows
7. Buggy07: for each change you made, one line: which failing tests (symptom group) it fixed, and why the old line caused them.
8. Why does `Buggy07SmsFromPool` count with a `HashMap<Character, Integer>` and not an `int[26]`? A. a map is faster · B. any `char` is allowed, so `c - 'a'` could be negative or ≥ 26 · C. a map keeps insertion order
9. `canBuild` time and space (n = text length, m = pool length, d = distinct pool chars): A. O(n · m) time, O(1) space · B. O(n + m) time, O(d) space · C. O(m log m) time, O(m) space
10. In Largest Rectangle, after popping bar `h` at index `i`, the width is `i` if the stack is empty, else `i - stack.peek() - 1`. Explain the empty case geometrically: what does an empty stack say about every bar to the left of the popped one?

</details>

<details><summary>🔒 Q10 (open only after redo 2)</summary>

- **Q10.** The stack keeps, below each index, the nearest shorter bar on its left. Empty below the popped bar = no bar to its left is shorter than `h`, so the rectangle of height `h` stretches from index 0 to `i - 1`: width `i`.

</details>

## 🔁 Redos (cold, cap 2)

| # | Redo | Stub | Run | When | Done when | Status |
|---|---|---|---|---|---|---|
| 1 | `AsteroidCollision` (+1, due since 1 Nov) | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | `mvn test -Dtest=AsteroidCollisionRedoNov17Test` | morning, first | 28/28, cold | ⬜ 0/28 |
| 2 | `Day04LargestRectangle` (+1, due since 6 Nov; write the whole method) | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | `mvn test -Dtest=Day04LargestRectangleRedoNov28Test` | evening | 36/36, cold | ⬜ 0/36 |

- **Redo day reminder:** same blank stubs; do not open `dsa/stack/AsteroidCollision.java`, `dailytests/Day04LargestRectangle.java` or old day files. A copy counts as not passed.
- Pattern line + time/space (each with a **because**) + 3-5 lines of plain-English pseudocode first, then the timer. Push even if red: a red cold push is data, not a fail.
- Missed again → Thu 3 Dec becomes Asteroid + Day04 and every later pair (Day01ArrayStack + Day00 next) moves one more day.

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

- Task 1.1 steps 2-4 (test 2, `roles`, `permissions`, join tables, test 1) · 🏦 · 🟡
- Write-ups carried since Sat: Day06 loop bound (exact exception, 30-char case) + Two Sum `put` with duplicates · 🐞/🧩 · ⬜ (questions in [day39.md item 3](../archive/tasks/day39.md#3--buggy-slot-open-write-ups-mon-no-round-10-min))
- Day 38 Q5 (`AuthSchemaIT` exact `Set` equality) · 🏦 · ⬜ with step 4
- Frequency-counting pack: `firstRepeated` (15 min) · 🧩 · ⬜ (`int[26]` vs `HashMap` now covered by Q8)
- CarFleet single-pair follow-up; `ScoreOfParentheses` follow-ups · 🧩 · ⬜
- Friday 🐞 `Buggy08` (Arrays & Hashing) · 🐞 · ⛔ until `Buggy07` is 22/22

## 🌙 Evening (filled by the evening review)

| Track | Score /10 | Evidence |
|---|---|---|
| 🧩 DSA | — (unscored) | No student commits since `a7ba6d5` (27 Nov); today only Lumi's 3 morning commits (`3fe7ce7`, `2ac5e7c`, `5343e4a`, ~6:13 AM IST); no chat answers. Fresh clone: `TopKFrequentElementsTest` 0/27 (stub), `AsteroidCollisionRedoNov17Test` 0/28, `Day04LargestRectangleRedoNov28Test` 0/36; Q1-Q5, Q10 open |
| 🏦 Banking | — (unscored) | Still only `V1` in `db/migration`; `AuthSchemaIT` 0/2 stubs; `-DskipITs verify` ✅, **integration tests not run** (no Docker on the review box) |
| 🐞 Buggy | — (unscored) | `Buggy07SmsFromPool` untouched, 12/22 as shipped (10 failing); Q7-Q9 open; last score 8 (27 Nov) |

| Tonight (in order) | Tomorrow |
|---|---|
| 1. 🧩 Top K: G1-G5 answers + 3-5 pseudocode lines first, then the 4 skeleton blanks; push even if red · 2. 🏦 Task 1.1 step 1 (1a decision comments + 1b `auth.users` + index in V2), push · 3. 🐞 `Buggy07` (15 min, read the 10 failing tests first), push · 4. 🔁 Asteroid redo, cold 25 min (LargestRect only if energy is left) | Thu 3 Dec: Top K pseudocode first, then the blanks (day 4; still blocks any new problem) · 🏦 Task 1.1 step 1 if still open (else step 2) · 🐞 `Buggy07` (Friday's round waits for it) · 🔁 Asteroid + LargestRect cold (moved to Thu 3 Dec tonight, no gap change; later queue one day later) |

<details><summary>📋 Review details (2 Dec, ~8 PM IST)</summary>

- **Today's commits (IST):** `3fe7ce7`, `2ac5e7c`, `5343e4a` (~6:13 AM, Day 41 morning session by Lumi). Last student code `a7ba6d5` (27 Nov 9:33 PM). No chat answers for Q1-Q10. 5th quiet day (28 Nov-2 Dec).
- **Fresh clone at `5343e4a`, JDK 21.0.13:** `mvn test` ✅ **807 run, 0 failures, 0 errors** (green, no break). `mvn test -Popen` ❌ 113 run / 101 red = `TopKFrequentElementsTest` 0/27 · `AsteroidCollisionRedoNov17Test` 0/28 · `Day04LargestRectangleRedoNov28Test` 0/36 · `Buggy07SmsFromPoolTest` 12/22 (same as this morning). Nothing passed → `open-stubs.txt`, PROBLEMS.md unchanged.
- **Banking:** no Docker → `mvn -f banking-app/pom.xml -DskipITs verify` ✅ BUILD SUCCESS (0 unit tests; `BankingApplicationIT`, `AuthSchemaIT` skipped); **integration tests not run**. No new code; TASKS.md unchanged (1.1 🟡, day 9).
- **Topics:** ⬜ Pending: Top K (bucket by count), Buggy07 (frequency map), Asteroid + LargestRect cold redos, Task 1.1 step 1 (V2 `auth.users` + index), Q1-Q10, 📌 items. No topic moved today (no new evidence). 🔴 Cold recall stays the weak spot (pack in [day38.md item 1](../archive/tasks/day38.md#1--cold-recall-pack-carried-weekend-review-15-min)). ⛔ Blocked: none.
- **Redos:** none attempted → none graded, no gap changed; both moved to Thu 3 Dec at this review (queue one day later, last graduation Sat 6 Feb 2027; the 10 PM check does not shift again). No cosmetic fixes, no new mistakes logged (no new work). Count stays **11 of 45-50**.
- **Note:** one red push tonight (Top K pseudocode + blanks, 15 min) breaks the 5-day gap; that is worth more than finishing everything.

</details>

## 🌒 End of day (filled by the 10 PM check)

| Time (IST) | What changed | Result |
|---|---|---|
| 10:00 PM | No student commits or chat answers after the 8 PM review (tip `d3517ac`). Nothing to test; scores stay — — —; redo queue NOT shifted again (already moved to Thu 3 Dec at 8 PM). | No change · open: TopK 0/27, Buggy07 12/22, Asteroid redo 0/28, LargestRect redo 0/36, Task 1.1 🟡 |
| — | **Tomorrow's first task (Thu 3 Dec):** Top K: 3–5 lines of plain-English pseudocode, then fill the 4 skeleton blanks and push (even red). | ⬜ |

<details><summary>🧹 Coach notes (state, housekeeping)</summary>

- State ~6:15 AM IST: tip `299b453` (Day 40 evening review); no 10 PM check on 1 Dec; no student commits after `a7ba6d5` (27 Nov), 5th day without activity. Scratch clone: `mvn test` 807/807 green; `-Popen` 113 run / 101 red (TopK 0/27, Asteroid redo 0/28, LargestRect redo 0/36, Buggy07 12/22).
- Golden rule: Top K unfinished → carried (day 3, past the 2-day limit → near-full skeleton, 4 blanks, verified 27/27 when filled; reference not pushed), no new problem. Task 1.1 unfinished → carried (day 9), step 1 split into 1a/1b; stays 🟡 in `banking-app/TASKS.md` (no change). No SQL, entity or test logic written for him.
- Wednesday buggy slot → the open `Buggy07` (no new round). Write-ups stay in 📌 Pending.
- Redos: Tue 1 pair missed with no 10 PM check → moved at this session to Wed 2 Dec (same stubs, no gap change); every later slot one day later in `redo-schedule.md`; last graduation Fri 5 Feb 2027 if all clean. No new redo files; `open-stubs.txt` unchanged.
- Housekeeping: `tasks/day36.md` → `archive/tasks/day36.md` (last 5 kept: day37-41), relative links re-pointed.
- No new conceptual mistakes; nothing logged. No cosmetic fixes (no new student code).
- Legend: 🧩 DSA · 🏦 Banking · 🐞 buggy · 🔁 redo · ⬜ `NOT_STARTED` · 🟡 `IN_PROGRESS` · ✅ `COMPLETED` · 🔴 `REVISION_REQUIRED` · ⛔ `BLOCKED`. Day 41.

</details>
