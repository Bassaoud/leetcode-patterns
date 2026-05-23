package com.leetcode.knapsack;

/**
 * LeetCode 474 — Ones and Zeroes
 * https://leetcode.com/problems/ones-and-zeroes/
 *
 * Pattern : 0/1 Knapsack (2D DP)
 * Complexite : O(n * m * l) temps ou m=zeroes, l=ones
 */
public class OnesAndZeroes {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        for (String s : strs) {
            int zeroes = 0, ones = 0;
            for (char c : s.toCharArray()) {
                if (c == '0') zeroes++;
                else ones++;
            }
            for (int i = m; i >= zeroes; i--) {
                for (int j = n; j >= ones; j--) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - zeroes][j - ones] + 1);
                }
            }
        }
        return dp[m][n];
    }
}
