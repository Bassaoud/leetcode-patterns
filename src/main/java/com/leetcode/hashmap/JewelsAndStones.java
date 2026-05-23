package com.leetcode.hashmap;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 771 — Jewels and Stones
 * https://leetcode.com/problems/jewels-and-stones/
 *
 * Pattern : HashSet O(1) lookup
 * Complexite : O(n + m) temps, O(n) espace
 */
public class JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        Set<Character> jewelSet = new HashSet<>();
        for (char c : jewels.toCharArray()) jewelSet.add(c);
        int count = 0;
        for (char c : stones.toCharArray()) {
            if (jewelSet.contains(c)) count++;
        }
        return count;
    }
}
