package com.prashant.dsa.arrayshashing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TopKFrequentElementsTest {
    private TopKFrequentElements sol;

    @BeforeEach
    void setUp() { sol = new TopKFrequentElements(); }

    /** Any valid answer: k distinct input values, and nothing left out beats anything returned. */
    private static void assertValidTopK(int[] nums, int k, int[] result) {
        assertNotNull(result, "result must not be null");
        assertEquals(k, result.length, "must return exactly k values");
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) freq.merge(x, 1, Integer::sum);
        Set<Integer> chosen = new HashSet<>();
        for (int x : result) {
            assertTrue(freq.containsKey(x), "returned a value not in the input: " + x);
            assertTrue(chosen.add(x), "returned the same value twice: " + x);
        }
        int minChosen = Integer.MAX_VALUE;
        for (int x : chosen) minChosen = Math.min(minChosen, freq.get(x));
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (!chosen.contains(e.getKey())) {
                assertTrue(e.getValue() <= minChosen,
                        "left out " + e.getKey() + " (count " + e.getValue() + ") but returned a value with count " + minChosen);
            }
        }
    }

    /** Unique answer: compare as a sorted array. */
    private void check(int[] nums, int k, int... expected) {
        int[] result = sol.topKFrequent(nums, k);
        assertValidTopK(nums, k, result);
        int[] got = result.clone();
        int[] exp = expected.clone();
        Arrays.sort(got);
        Arrays.sort(exp);
        assertArrayEquals(exp, got);
    }

    // ---------- normal ----------

    @Test @DisplayName("normal: LeetCode example 1, [1,1,1,2,2,3] k=2 -> [1,2]")
    void example1() { check(new int[]{1, 1, 1, 2, 2, 3}, 2, 1, 2); }

    @Test @DisplayName("normal: LeetCode example 2, [1] k=1 -> [1]")
    void example2() { check(new int[]{1}, 1, 1); }

    @Test @DisplayName("normal: k=1 picks the single most frequent value")
    void kOne() { check(new int[]{5, 3, 5, 7, 5, 3}, 1, 5); }

    @Test @DisplayName("normal: most frequent value appears last and unsorted, still found")
    void mostFrequentLast() { check(new int[]{9, 8, 7, 4, 4, 4, 4}, 1, 4); }

    @Test @DisplayName("normal: interleaved values, counts 4/3/2/1, k=3 -> top three")
    void interleaved() { check(new int[]{1, 2, 3, 4, 1, 2, 3, 1, 2, 1}, 3, 1, 2, 3); }

    @Test @DisplayName("normal: k equals the number of distinct values -> every distinct value")
    void kEqualsDistinct() { check(new int[]{3, 1, 2, 3, 1, 3}, 3, 1, 2, 3); }

    @Test @DisplayName("normal: result order does not matter (any order accepted)")
    void anyOrder() {
        int[] r = sol.topKFrequent(new int[]{2, 2, 1, 1, 1, 3, 3, 3, 3}, 2);
        assertValidTopK(new int[]{2, 2, 1, 1, 1, 3, 3, 3, 3}, 2, r);
        Set<Integer> s = new HashSet<>();
        for (int x : r) s.add(x);
        assertEquals(Set.of(3, 1), s);
    }

    // ---------- edge ----------

    @Test @DisplayName("edge: single element array, k=1")
    void singleElement() { check(new int[]{42}, 1, 42); }

    @Test @DisplayName("edge: every element the same value, k=1")
    void allSame() { check(new int[]{6, 6, 6, 6, 6}, 1, 6); }

    @Test @DisplayName("edge: all distinct (every count 1), k=2 -> any two distinct input values")
    void allDistinctTie() {
        int[] nums = {10, 20, 30, 40};
        assertValidTopK(nums, 2, sol.topKFrequent(nums, 2));
    }

    @Test @DisplayName("edge: tie at the k-th place, [1,1,2,2,3] k=1 -> 1 or 2, never 3")
    void tieAtBoundary() {
        int[] nums = {1, 1, 2, 2, 3};
        int[] r = sol.topKFrequent(nums, 1);
        assertValidTopK(nums, 1, r);
        assertNotEquals(3, r[0]);
    }

    @Test @DisplayName("edge: tie below the cut does not matter, [5,5,5,1,2] k=1 -> [5]")
    void tieBelowCut() { check(new int[]{5, 5, 5, 1, 2}, 1, 5); }

    @Test @DisplayName("edge: negative values counted correctly, [4,4,-1,-1,-1,7] k=1 -> [-1]")
    void negatives() { check(new int[]{4, 4, -1, -1, -1, 7}, 1, -1); }

    @Test @DisplayName("edge: zero is a normal value, [0,0,0,1,1,-1] k=2 -> [0,1]")
    void zero() { check(new int[]{0, 0, 0, 1, 1, -1}, 2, 0, 1); }

    @Test @DisplayName("edge: Integer.MIN_VALUE and MAX_VALUE as values (no value-indexed array)")
    void extremeValues() {
        check(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE,
                        Integer.MAX_VALUE, Integer.MAX_VALUE, 0}, 2,
              Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Test @DisplayName("edge: MIN_VALUE, -1 and MAX_VALUE kept apart (no abs / negate / hash tricks)")
    void extremeValuesApart() {
        check(new int[]{-1, -1, -1, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE}, 1, -1);
    }

    @Test @DisplayName("edge: count equals n (one value fills the whole array, bucket index n)")
    void countEqualsLength() {
        int[] nums = new int[1000];
        Arrays.fill(nums, -7);
        check(nums, 1, -7);
    }

    @Test @DisplayName("edge: no duplicates in the result when one value dominates, k=2")
    void noDuplicateInResult() { check(new int[]{8, 8, 8, 8, 8, 8, 9}, 2, 8, 9); }

    @Test @DisplayName("edge: the caller's array is not modified")
    void inputNotModified() {
        int[] nums = {3, 1, 3, 2, 1, 3};
        int[] copy = nums.clone();
        sol.topKFrequent(nums, 2);
        assertArrayEquals(copy, nums);
    }

    // ---------- failure ----------

    @Test @DisplayName("failure: null array throws IllegalArgumentException")
    void nullArray() {
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(null, 1));
    }

    @Test @DisplayName("failure: empty array throws IllegalArgumentException (no k can be valid)")
    void emptyArray() {
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[0], 1));
    }

    @Test @DisplayName("failure: k = 0 throws IllegalArgumentException")
    void kZero() {
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[]{1, 2}, 0));
    }

    @Test @DisplayName("failure: negative k (incl. Integer.MIN_VALUE) throws IllegalArgumentException")
    void kNegative() {
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[]{1, 2}, -1));
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[]{1, 2}, Integer.MIN_VALUE));
    }

    @Test @DisplayName("failure: k > distinct values (incl. k = n with duplicates, Integer.MAX_VALUE) throws IllegalArgumentException")
    void kTooLarge() {
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[]{1, 1, 2}, 3));
        assertThrows(IllegalArgumentException.class, () -> sol.topKFrequent(new int[]{1, 1, 2}, Integer.MAX_VALUE));
    }

    // ---------- large ----------

    @Test @DisplayName("large: 180 300 values, 600 distinct with distinct counts, k=10 within 2 s")
    void largeDistinctCounts() {
        // value v-300 (v = 0..599) appears v+1 times -> the top 10 are 290..299 (unique answer)
        int total = 0;
        for (int v = 0; v < 600; v++) total += v + 1;
        int[] nums = new int[total];
        int i = 0;
        for (int v = 0; v < 600; v++) for (int c = 0; c <= v; c++) nums[i++] = v - 300;
        Random rnd = new Random(42);
        for (int j = nums.length - 1; j > 0; j--) {
            int r = rnd.nextInt(j + 1);
            int t = nums[j]; nums[j] = nums[r]; nums[r] = t;
        }
        int[] result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> sol.topKFrequent(nums, 10));
        int[] got = result.clone();
        Arrays.sort(got);
        assertArrayEquals(new int[]{290, 291, 292, 293, 294, 295, 296, 297, 298, 299}, got);
    }

    @Test @DisplayName("large: 200 000 random values (wide range), k=50 within 2 s, any valid answer")
    void largeRandom() {
        Random rnd = new Random(7);
        int[] nums = new int[200_000];
        for (int j = 0; j < nums.length; j++) nums[j] = rnd.nextInt(20_000) - 10_000;
        int[] result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> sol.topKFrequent(nums, 50));
        assertValidTopK(nums, 50, result);
    }

    @Test @DisplayName("large: 100 000 all-distinct values, k = n within 2 s (every value returned)")
    void largeAllDistinctKEqualsN() {
        int n = 100_000;
        int[] nums = new int[n];
        for (int j = 0; j < n; j++) nums[j] = j * 3 - 150_000;
        int[] result = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> sol.topKFrequent(nums, n));
        assertValidTopK(nums, n, result);
    }
}
