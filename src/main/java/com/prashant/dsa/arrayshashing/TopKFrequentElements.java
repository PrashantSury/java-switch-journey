package com.prashant.dsa.arrayshashing;

/**
 * Top K Frequent Elements (LeetCode 347, NeetCode 150, Arrays &amp; Hashing, problem 5 of 9).
 * Full spec, hints and knowledge checks: tasks/day39.md, "Top K Frequent Elements".
 *
 * <h2>Why this problem matters</h2>
 * <p>Step 1 is the frequency counting you already did in Valid Anagram and Group Anagrams.
 * Step 2 is new: pick the k biggest counts <b>without sorting everything</b>. Interviewers use
 * it to see whether you know a heap of size k and the bucket trick, and when each one wins.</p>
 *
 * <h2>The story</h2>
 * <p>Fraud dashboard: given today's list of merchant ids from card transactions, show the
 * k merchants that appear most often.</p>
 *
 * <h2>Worked example</h2>
 * <pre>
 * nums = [1,1,1,2,2,3], k = 2  ->  [1,2]   (counts: 1->3, 2->2, 3->1)
 * nums = [1],           k = 1  ->  [1]
 * nums = [4,4,-1,-1,-1,7], k = 1 -> [-1]
 * </pre>
 *
 * <h2>Rules the suite enforces</h2>
 * <ul>
 *   <li>{@code null} array throws {@link IllegalArgumentException}.</li>
 *   <li>{@code k < 1}, or {@code k} greater than the number of <b>distinct</b> values, throws
 *       {@link IllegalArgumentException} (so an empty array always throws).</li>
 *   <li>Returns exactly {@code k} distinct values, in <b>any order</b>.</li>
 *   <li>Ties: if several values share the k-th count, any of them is accepted, as long as no
 *       value left out has a higher count than a value returned.</li>
 *   <li>Values can be anything in {@code int}: negatives, zero, {@code Integer.MIN_VALUE},
 *       {@code Integer.MAX_VALUE}.</li>
 *   <li>The caller's array must <b>not</b> be modified.</li>
 *   <li>200 000 values must finish within 2 seconds.</li>
 * </ul>
 *
 * <p>Before any Java: 3-5 lines of plain-English pseudocode and a brute-force comment,
 * then three comment lines for pattern, time and space, each with a "because" saying
 * where the cost comes from (counting vs picking the top k).</p>
 */
public class TopKFrequentElements {

    // Pseudocode:
    //
    // Brute force (and its cost, because ...):
    //
    // How I pick the top k without sorting all n values:
    //
    // Pattern:
    // Time:  O(?) because
    // Space: O(?) because

    public int[] topKFrequent(int[] nums, int k) {
        // TODO: write by hand
        throw new UnsupportedOperationException("TODO: Top K Frequent Elements");
    }

    public static void main(String[] args) {
        TopKFrequentElements t = new TopKFrequentElements();
        System.out.println(java.util.Arrays.toString(t.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
        // expected (any order): [1, 2]
        System.out.println(java.util.Arrays.toString(t.topKFrequent(new int[]{1}, 1)));   // expected: [1]
    }
}
