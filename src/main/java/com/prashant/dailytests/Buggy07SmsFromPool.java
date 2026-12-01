package com.prashant.dailytests;

import java.util.HashMap;
import java.util.Map;

/**
 * Buggy07 (Tuesday buggy round, Arrays &amp; Hashing: frequency counting with a HashMap).
 * Full spec, rules table and test groups: tasks/day40.md, item 3.
 *
 * <h2>The story</h2>
 * <p>The bank's SMS gateway can only print characters from an approved character pool
 * that compliance signs off each night. Every character in the pool can be used
 * <b>at most once</b>. Before an alert is queued, the gateway checks whether the alert
 * text can be built from the pool. Return {@code true} if it can, {@code false} if not.</p>
 *
 * <h2>Examples</h2>
 * <pre>
 * text "a",    pool "b"      -> false   ('a' is not in the pool)
 * text "aa",   pool "ab"     -> false   (only one 'a' available)
 * text "aa",   pool "aab"    -> true
 * text "OTP",  pool "PTO"    -> true    (order does not matter)
 * text "",     pool "xyz"    -> true    (nothing to print)
 * </pre>
 *
 * <h2>Rules</h2>
 * <ul>
 *   <li>{@code null} text or {@code null} pool throws {@link IllegalArgumentException}.</li>
 *   <li>Any {@code char} is allowed (digits, spaces, symbols, non-ASCII like '₹').
 *       Case-sensitive: 'A' and 'a' are different characters.</li>
 *   <li>Each pool character can be used at most once.</li>
 *   <li>1 000 000 characters must finish within 1 second.</li>
 * </ul>
 *
 * <p>The code compiles. Some tests fail. Fix it with the smallest changes; don't rewrite.
 * Write a one-line comment above each fix: symptom → cause.</p>
 */
public class Buggy07SmsFromPool {

    public boolean canBuild(String text, String pool) {
        if (text == null || pool == null) {
            throw new IllegalArgumentException("text and pool must not be null");
        }
        if (text.length() >= pool.length()) {
            return false;
        }

        Map<Character, Integer> left = new HashMap<>();
        for (int i = 0; i < pool.length(); i++) {
            left.merge(pool.charAt(i), 1, Integer::sum);
        }

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            int remaining = left.getOrDefault(c, 0) - 1;
            if (remaining <= 0) {
                return false;
            }
            left.put(c, remaining);
        }
        return true;
    }

    public static void main(String[] args) {
        Buggy07SmsFromPool g = new Buggy07SmsFromPool();
        System.out.println(g.canBuild("aa", "aab"));   // expected: true
        System.out.println(g.canBuild("OTP", "PTO"));  // expected: true
    }
}
