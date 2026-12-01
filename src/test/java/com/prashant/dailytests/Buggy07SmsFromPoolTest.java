package com.prashant.dailytests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class Buggy07SmsFromPoolTest {
    private Buggy07SmsFromPool gw;

    @BeforeEach
    void setUp() { gw = new Buggy07SmsFromPool(); }

    private void check(boolean expected, String text, String pool) {
        assertEquals(expected, gw.canBuild(text, pool),
                () -> "text=\"" + text + "\", pool=\"" + pool + "\"");
    }

    // ---------- normal ----------

    @Test @DisplayName("normal: 'a' from 'b' -> false, character missing")
    void missingChar() { check(false, "a", "b"); }

    @Test @DisplayName("normal: 'aa' from 'ab' -> false, only one 'a' in the pool")
    void notEnoughCopies() { check(false, "aa", "ab"); }

    @Test @DisplayName("normal: 'aa' from 'aab' -> true, both copies used")
    void enoughCopies() { check(true, "aa", "aab"); }

    @Test @DisplayName("normal: 'OTP' from 'PTOX' -> true, order does not matter")
    void orderDoesNotMatter() { check(true, "OTP", "PTOX"); }

    @Test @DisplayName("normal: 'abc' from 'aabbcc' -> true, spare characters are fine")
    void spareCharacters() { check(true, "abc", "aabbcc"); }

    @Test @DisplayName("normal: alert 'OTP 4821' from a pool holding exactly those characters plus extras -> true")
    void otpAlert() { check(true, "OTP 4821", "1284 PTO-XYZ"); }

    @Test @DisplayName("normal: 'abca' from 'abcd' -> false, the second 'a' is missing")
    void secondCopyMissingAtEnd() { check(false, "abca", "abcd"); }

    // ---------- edge ----------

    @Test @DisplayName("edge: empty text from empty pool -> true")
    void bothEmpty() { check(true, "", ""); }

    @Test @DisplayName("edge: empty text from a non-empty pool -> true")
    void emptyText() { check(true, "", "xyz"); }

    @Test @DisplayName("edge: non-empty text from an empty pool -> false")
    void emptyPool() { check(false, "a", ""); }

    @Test @DisplayName("edge: single character, same as the pool -> true")
    void singleSame() { check(true, "a", "a"); }

    @Test @DisplayName("edge: same length, anagram of the pool ('OTP' from 'PTO') -> true")
    void sameLengthAnagram() { check(true, "OTP", "PTO"); }

    @Test @DisplayName("edge: same length, not an anagram ('aab' from 'abb') -> false")
    void sameLengthNotAnagram() { check(false, "aab", "abb"); }

    @Test @DisplayName("edge: text longer than the pool -> false")
    void textLonger() { check(false, "aaaa", "aaa"); }

    @Test @DisplayName("edge: uses the last copy of a character in the middle of the text ('bab' from 'abbc') -> true")
    void lastCopyUsed() { check(true, "bab", "abbc"); }

    @Test @DisplayName("edge: case-sensitive: 'A' from 'a' -> false")
    void caseSensitive() { check(false, "A", "a"); }

    @Test @DisplayName("edge: non-ASCII and spaces: 'Rs ₹' from '₹ sR!' -> true")
    void nonAscii() { check(true, "Rs ₹", "₹ sR!"); }

    @Test @DisplayName("edge: char 0 and char 65535 are ordinary characters -> true")
    void extremeChars() { check(true, "\u0000\uFFFF", "\uFFFF\u0000x"); }

    // ---------- failure ----------

    @Test @DisplayName("failure: null text throws IllegalArgumentException")
    void nullText() { assertThrows(IllegalArgumentException.class, () -> gw.canBuild(null, "abc")); }

    @Test @DisplayName("failure: null pool throws IllegalArgumentException")
    void nullPool() { assertThrows(IllegalArgumentException.class, () -> gw.canBuild("abc", null)); }

    // ---------- large ----------

    @Test @DisplayName("large: 1 000 000 'a' from 1 000 000 'a' -> true within 1 s")
    void largeExact() {
        String s = "a".repeat(1_000_000);
        assertTimeoutPreemptively(Duration.ofSeconds(1), () -> check(true, s, s));
    }

    @Test @DisplayName("large: 999 999 'a' + 'b' from 1 000 000 'a' -> false within 1 s")
    void largeLastMissing() {
        String text = "a".repeat(999_999) + "b";
        String pool = "a".repeat(1_000_000);
        assertTimeoutPreemptively(Duration.ofSeconds(1), () -> check(false, text, pool));
    }
}
