package com.leetcode.fibonacci;

/**
 * LeetCode 70 — Climbing Stairs
 * https://leetcode.com/problems/climbing-stairs/
 *
 * Pattern : Fibonacci (DP)
 * Complexite : O(n) temps, O(1) espace
 */
public class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
