package com.leetcode.bitmanipulation;

/**
 * LeetCode 338 — Counting Bits
 * https://leetcode.com/problems/counting-bits/
 *
 * Pattern : Bit Manipulation (DP)
 * Complexite : O(n) temps, O(n) espace
 */
public class CountingBits {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }
}
