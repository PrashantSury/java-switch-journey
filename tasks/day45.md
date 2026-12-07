# Day 45 · Mon 7 Dec · ~45 min (+15 buffer)

**Focus:** Monday restart plan, same 3 small items: 🧩 Top K: pick 2 letters, push (even red) · 🏦 Task 1.1 step 1a choices (chat is fine) · 🔁 Asteroid cold pseudocode (10 min) · **Count:** 11 of 45-50 verified (Monday check) · **Done when:** `TopKFrequentElementsTest` pushed (27/27 = ✅), 5 decisions answered, Asteroid pseudocode in · Run `git pull` first · Stuck 15 min → ask Lumi.

## ✅ Today

| # | Track | Item | File | Tests | Time | Status |
|---|---|---|---|---|---|---|
| 1 | 🧩 | Top K Frequent Elements (carried since Mon 30 Nov: full skeleton, 2 blanks as A/B/C choices) · **do this first** | `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` | 0/27 | 20 | ⬜ |
| 2 | 🏦 | Task 1.1 step **1a**: 5 A/B decisions + "because" (chat is fine) | `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` | 0/2 | 15 | 🟡 |
| 3 | 🔁 | `AsteroidCollisionRedoNov17`: cold, **pseudocode only**, 10-min timer | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | 0/28 | 10 | ⬜ |
| 4 | 🐞 | `Buggy07SmsFromPool` (Monday buggy slot: optional carry-over, only after 1-3) | `src/main/java/com/prashant/dailytests/Buggy07SmsFromPool.java` | 12/22 | 15 | ⬜ |

> Short on time: row 1 only: reply `A = ?, B = ?` in chat (2 min) **or** type the 2 letters into the skeleton → `mvn test -Dtest=TopKFrequentElementsTest` → push.

## 🔎 Since yesterday

| Item | Result | Status |
|---|---|---|
| Student commits after the Day 44 10 PM check (tip `f457b65`) | none; last student code `a7ba6d5` (27 Nov 9:33 PM IST); no chat answers | — |
| `TopKFrequentElements` | still the stub, 0/27 → same multiple-choice skeleton (strongest hint) + new chat-only option | ⬜ |
| 🏦 Task 1.1 | no V2 yet; `AuthSchemaIT` 0/2 → today only step 1a | 🟡 |
| 🔁 Asteroid · LargestRect | blank stubs 0/28 · 0/36, missed 6 Dec (not failed) → due today | ⬜ |
| 🐞 `Buggy07SmsFromPool` | untouched, 12/22 → optional (`Buggy08` waits) | ⬜ |

<details><summary>📖 Review details</summary>

| Check (~6:10 AM IST Mon 7 Dec) | Result |
|---|---|
| Commits after `f457b65` (Day 44 10 PM check) | none, so no code changed since the 6 Dec evening fresh-clone run |
| Last measured suites (6 Dec evening, `c8e6e8e`) | `mvn test` 807/807 green · `-Popen` 113 run / 101 red (TopK 0/27, Asteroid 0/28, LargestRect 0/36, Buggy07 12/22) · banking `-DskipITs verify` ✅, ITs not run (no Docker) |
| Not re-run this morning | no new code to test; repo read through GitHub only |
| Plan | restart plan kept (~45 min, Top K first); Monday buggy slot = optional Buggy07 carry-over, no new round |
| Cosmetic fixes | none (no new student code) |

</details>

## 1. 🧩 Top K Frequent Elements (carried, ~20 min) · do this first

- **Goal:** count every value in a `HashMap`, put each value in `buckets[count]`, walk the buckets from the top until k values are taken.
- **File:** `src/main/java/com/prashant/dsa/arrayshashing/TopKFrequentElements.java` (`public int[] topKFrequent(int[] nums, int k)`)
- **Run:** `mvn test -Dtest=TopKFrequentElementsTest` (27 tests: normal, edge, failure, large)
- **Done when:** 27/27 pushed, 3-5 lines of plain-English pseudocode at the top, and pattern / time / space lines that each say **because**.
- **Hint rule (strongest so far):** same skeleton; each blank has 3 choices. Write the pseudocode (5 min), pick a letter for A and B, and add one comment saying **why** the others are wrong. **New:** too tired to open the IDE? Reply `A = ?, B = ?` in chat and Lumi checks it against the tests; it still counts ✅ only once pushed green. Stuck 15 min → ask Lumi.
- **Answer:** Q1-Q3 before the 🔒 block.

<details><summary>📖 Spec and teaching (recap + guiding questions, unchanged since day 2)</summary>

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

<details><summary>🧱 Skeleton: copy it, pick one choice per blank</summary>

```java
public int[] topKFrequent(int[] nums, int k) {
    if (nums == null) throw new IllegalArgumentException("nums must not be null");
    Map<Integer, Integer> count = new HashMap<>();
    for (int x : nums) {
        count.merge(x, 1, Integer::sum);
    }
    if (/* BLANK A */) throw new IllegalArgumentException("k out of range");

    @SuppressWarnings("unchecked")
    List<Integer>[] buckets = new List[nums.length + 1];
    for (Map.Entry<Integer, Integer> e : count.entrySet()) {
        int c = e.getValue();
        if (buckets[c] == null) buckets[c] = new ArrayList<>();
        buckets[c].add(e.getKey());
    }

    int[] result = new int[k];
    int filled = 0;
    for (int f = nums.length; /* BLANK B */; f--) {
        if (buckets[f] == null) continue;
        for (int v : buckets[f]) {
            if (filled == k) break;
            result[filled++] = v;
        }
    }
    return result;
}
```

| Blank | Choices (only one passes all 27 tests) |
|---|---|
| A (after counting) | a. `k < 1 \|\| k > nums.length` · b. `k < 1 \|\| k > count.size()` · c. `k <= 0 && k > count.size()` |
| B (loop condition) | a. `f >= 1 && filled < k` · b. `f <= nums.length` · c. `f > 1 && filled < k` |

- Try each wrong choice in your head on `[1, 1]` with k = 2 (A) and `[1, 2]` with k = 2 (B) before you pick.
- After it is green: write one comment line per given line you did not write yourself, saying **why** it is there (e.g. why `filled == k` is checked inside the inner loop too).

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

**Blank answers.** Blank A = G2: `k < 1 || k > count.size()` · Blank B = `f >= 1 && filled < k`.

**G answers.** G1 `count.merge(x, 1, Integer::sum)` · G2 `k < 1 || k > count.size()` · G3 `nums.length + 1` · G4 `buckets[c]` (`if (buckets[c] == null) buckets[c] = new ArrayList<>();`) · G5 start at `nums.length`, go down to 1, stop when `f < 1` or `filled == k`.

</details>

## 2. 🏦 Banking: Task 1.1 V2 auth tables + `AuthSchemaIT` (carried, ~15 min today)

- **Goal (restart plan):** **1a only** today: the 5 A/B decisions below, one letter + one "because" each (chat reply is fine, ~15 min). 1b (`auth.users` + `ux_users_username_lower`) only if you still have energy.
- **Files:** `banking-app/src/main/resources/db/migration/V2__create_auth_tables.sql` (you create it).
- **Run:** after 1b only: Docker Desktop running → `BankingApplicationIT` from IntelliJ (Flyway applies V2 on start). No Docker? Push the SQL anyway; Lumi reviews it line by line.
- **Done when (today):** the 5 decisions answered (chat or V2 comments). Task ✅ later at `AuthSchemaIT` 2/2.
- **First:** no endpoint yet, so no method × outcomes grid row; from Task 1.5 fill the grid and ask "what does Spring already handle?" before adding any handler. Don't boot the app between 1a and 1b (Flyway would lock a comments-only V2 checksum).
- **Interview:** why a unique index on `lower(username)`, and not an `existsByUsername` check in the service? (✅ 27 Nov; today's check is Q6)

<details><summary>🪜 Stronger hint (since day 10): the 5 decisions as multiple choice (circle one, add your "because"; the SQL stays yours)</summary>

```sql
-- Decision 1 (tables): A. users, roles, permissions + 2 join tables · B. one users table with a roles text column   because ____
-- Decision 2 (PK type): A. BIGINT identity id + UUID public_id · B. UUID id only   because ____
-- Decision 3 (case-insensitive username): A. UNIQUE (username) · B. unique index on lower(username)   because ____
-- Decision 4 (password column): A. password VARCHAR(50) · B. password_hash VARCHAR(100) holding a BCrypt string   because ____
-- Decision 5 (BaseEntity columns): created_at / updated_at TIMESTAMPTZ NOT NULL with A. DB DEFAULT now() · B. set by JPA auditing only   because ____
```

| Step | Do (~min) | Check before moving on |
|---|---|---|
| 1a (today, 5 min) | the 5 lines above, one letter + one "because" each; don't start the app yet | every line has a "because" |
| 1b (today, 15 min) | `CREATE TABLE auth.users` with `id`, `public_id`, `username`, `password_hash`, `enabled`, `created_at`, `updated_at`, `created_by`, `version` → then the unique index | push; `BankingApplicationIT` 1/1 if Docker is up |
| 2 | test 2 body (`usernameIsUniqueIgnoringCase`) | green → push |
| 3-4 | `roles`, `permissions`, the two join tables, test 1 | `AuthSchemaIT` 2/2 |

- **Stuck after 15 min:** paste your V2 in chat; Lumi reviews it line by line (Lumi will not write it).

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

## 3. 🐞 Buggy07: SMS from an approved character pool (Monday buggy slot, optional, ~15 min)

- **Today:** optional, only after rows 1-3 (restart plan: buggy waits until Top K is ✅). **Goal:** the code compiles, some tests fail. Find and fix the bug(s) with the **smallest** changes; don't rewrite.
- **File:** `src/main/java/com/prashant/dailytests/Buggy07SmsFromPool.java` (`public boolean canBuild(String text, String pool)`)
- **Run:** `mvn test -Dtest=Buggy07SmsFromPoolTest` (22 tests; 12/22 now)
- **Done when:** 22/22 pushed, a one-line `symptom → cause` comment above each fix, Q7-Q9 answered. `Buggy08` waits for this one.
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

- Same Q1-Q10 as Day 40-44 (none answered yet); reply in chat as `Q2 B`, etc. Today's minimum: Q2, Q3, Q6.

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
| 1 | `AsteroidCollision` (+1, due since 1 Nov) · **10-min pseudocode-only** cold attempt | `src/main/java/com/prashant/dailytests/redo/AsteroidCollisionRedoNov17.java` | `mvn test -Dtest=AsteroidCollisionRedoNov17Test` (only if you write Java) | after item 2 | 3-5 lines of plain-English pseudocode as comments in the blank stub, pushed or pasted in chat; 28/28 cold = full pass | ⬜ 0/28 |
| 2 | `Day04LargestRectangle` (+1, due since 6 Nov) · optional today | `src/main/java/com/prashant/dailytests/redo/Day04LargestRectangleRedoNov28.java` | `mvn test -Dtest=Day04LargestRectangleRedoNov28Test` | only if rows 1-3 are done | 36/36, cold | ⬜ 0/36 |

- **Redo day reminder (Monday):** same blank stubs; do not open `dsa/stack/AsteroidCollision.java`, `dailytests/Day04LargestRectangle.java` or old day files. A copy counts as not passed.
- **Restart plan:** Asteroid is pseudocode only today, 10-min timer, from memory. Lumi grades it in chat; it is the first step back, not the full pass.
- Pattern line + time/space (each with a **because**) before the pseudocode. Red or partial is data, not a fail.
- Missed again → the 10 PM check moves the pair to Tue 8 Dec and every later pair one more day.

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

- Task 1.1 step 1b (`auth.users` + index), then test 2, `roles`, `permissions`, join tables, test 1 · 🏦 · 🟡
- `Day04LargestRectangle` cold redo (if not done today) · 🔁 · ⬜
- `Buggy07SmsFromPool` 12/22, then `Buggy08` (Arrays & Hashing) · 🐞 · ⬜ / ⛔
- Write-ups: Day06 loop bound + Two Sum `put` with duplicates · 🐞/🧩 · ⬜ ([day39.md item 3](../archive/tasks/day39.md#3--buggy-slot-open-write-ups-mon-no-round-10-min))
- Day 38 Q5 (`AuthSchemaIT` exact `Set` equality) · 🏦 · ⬜ with step 4
- Frequency-counting pack `firstRepeated`; CarFleet / ScoreOf follow-ups · 🧩 · ⬜
- 🔴 Cold-recall pack in [day42.md evening](day42.md#-evening-filled-by-the-evening-review) · 🔁 · ⬜

## 🌙 Evening (filled by the evening review)

| Track | Score /10 | Evidence |
|---|---|---|
| 🧩 DSA | — (unscored) | No pushed work or chat answers today: only Lumi's morning commits (~6:09 AM IST). Fresh clone `8817a85`: `TopKFrequentElementsTest` 0/27 (stub) · ⬜ Pending |
| 🏦 Banking | — (unscored) | No V2 SQL pushed and no step 1a choices in chat; `AuthSchemaIT` 0/2 stubs; `-DskipITs verify` ✅, **integration tests not run** (no Docker) · Task 1.1 🟡 Pending (1a) |
| 🐞 Buggy | — (unscored) | `Buggy07SmsFromPool` untouched, 12/22 as shipped (10 failing) · ⬜ Pending (optional) |

| Tonight (in order) | Tomorrow |
|---|---|
| 1. 🧩 Top K: pick A + B from the choices (or reply `A = ?, B = ?` in chat), `mvn test -Dtest=TopKFrequentElementsTest`, push even if red (20 min) · 2. 🏦 Task 1.1 step 1a: 5 letters + one "because" each, in chat (15 min) · 3. 🔁 Asteroid: 3-5 lines of cold pseudocode in the redo stub or chat (10 min) · optional: LargestRect cold redo (0/36), `Buggy07` (12/22) | Tue 8 Dec: same restart plan: Top K first until ✅, then 1a, then Asteroid pseudocode. Nothing new until Top K is ✅; `Buggy07` (12/22, Tue buggy slot) and LargestRect redo (0/36) stay optional |

<details><summary>📋 Review details (7 Dec, ~8 PM IST)</summary>

- **Today's commits (IST):** `ce8e5d0`, `8817a85` (~6:09 AM, Day 45 morning session), all Lumi; before that `f457b65` (6 Dec 10:04 PM, Day 44 10 PM check). Last student code `a7ba6d5` (27 Nov 9:33 PM). No chat answers on the three tracks. 11th quiet day.
- **Fresh clone at `8817a85`, JDK 21.0.13:** `mvn test` ✅ **807 run, 0 failures, 0 errors** (green). `mvn test -Popen` ❌ 113 run / 101 red = TopK 0/27 · Asteroid redo 0/28 · LargestRect redo 0/36 · Buggy07 12/22. Nothing passed → `open-stubs.txt`, PROBLEMS.md unchanged.
- **Banking:** no Docker → `mvn -f banking-app/pom.xml -DskipITs verify` ✅ BUILD SUCCESS; **integration tests not run**. TASKS.md unchanged (1.1 🟡).
- **Topics:** ⬜ Pending: Top K, Task 1.1 step 1a, Buggy07, Asteroid + LargestRect cold redos. 🔴 Weak (unchanged): cold recall, pack in [day42.md](day42.md#-evening-filled-by-the-evening-review). ⛔ `Buggy08` waits for `Buggy07`. No Strong / Moderate change (nothing scored).
- **Redos:** none attempted → none graded, no gap changed; `redo-schedule.md` dates left for the 10 PM check. No cosmetic fixes, no mistakes logged. Count stays **11 of 45-50**.

</details>

## 🌒 End of day (filled by the 10 PM check)

| Time (IST) | What changed | Result |
|---|---|---|
| ~10:00 PM | 10 PM check: no student commits after the evening review (tip `de00dd8`), no chat answers; 11th quiet day | Nothing to test or grade; `mvn test` stays 807/807 green (no code change since the evening run); `open-stubs.txt`, PROBLEMS.md, `banking-app/TASKS.md` unchanged · scores stay — (unscored) · no new mistakes, no cosmetic fixes |
| ~10:00 PM | 🔁 Asteroid (0/28) + LargestRect (0/36) missed again (not failed: no gap changed) | Moved to **Tue 8 Dec**; every later redo slot one day later (Day01 + Day00 → Wed 9 Dec); last graduation Thu 11 Feb 2027 · [redo-schedule.md](../revision/redo-schedule.md) |
| | **Tomorrow's first task (Tue 8 Dec)** | 🧩 **Top K**: pick letters A + B from the choices (or reply `A = ?, B = ?` in chat), run `mvn test -Dtest=TopKFrequentElementsTest`, push even if red (20 min); then 🏦 Task 1.1 step 1a choices (chat is fine) |

<details><summary>🧹 Coach notes (state, housekeeping)</summary>

- State ~6:10 AM IST Mon 7 Dec: remote tip `f457b65` (Day 44 10 PM check); no student commits since `a7ba6d5` (27 Nov), 11th quiet day; no chat answers. Suites not re-run (no code change since the 6 Dec evening fresh clone: 807/807 green, `-Popen` 101 red).
- Monday: count line 11 of 45-50 (ceiling ~40 by 15 Jan if one problem lands every DSA day from now). No new problem while Top K is open (golden rule); no new buggy round (Monday slot, `Buggy07` open).
- Top K open 8 days: strongest hint already out (full skeleton, A/B/C blanks); added a chat-only letters option to lower the start cost. Task 1.1 stays 🟡 in `banking-app/TASKS.md` (no change); no SQL written for him.
- Redos: Mon 7 Dec pair (Asteroid + LargestRect) set by the 10 PM check; `redo-schedule.md` dates unchanged. No new redo files; `open-stubs.txt` unchanged.
- Housekeeping: `tasks/day40.md` → `archive/tasks/day40.md` (last 5 kept: day41-45); its relative links re-pointed; the one link in `redo-schedule.md` re-pointed.
- No new conceptual mistakes; nothing logged.
- Legend: 🧩 DSA · 🏦 Banking · 🐞 buggy · 🔁 redo · ⬜ `NOT_STARTED` · 🟡 `IN_PROGRESS` · ✅ `COMPLETED` · 🔴 `REVISION_REQUIRED` · ⛔ `BLOCKED`

</details>
