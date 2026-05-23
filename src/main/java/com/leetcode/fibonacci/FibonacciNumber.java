package com.leetcode.fibonacci;

/**
 * LeetCode 509 — Fibonacci Number
 * https://leetcode.com/problems/fibonacci-number/
 *
 * Pattern : Fibonacci (DP)
 * Complexite : O(n) temps, O(1) espace
 */
public class FibonacciNumber {
    public int fib(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
