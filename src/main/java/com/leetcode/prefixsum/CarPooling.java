package com.leetcode.prefixsum;

/**
 * LeetCode 1094 — Car Pooling
 * https://leetcode.com/problems/car-pooling/
 *
 * Pattern : Prefix Sum / Difference Array
 * Complexite : O(n + m) temps, O(m) espace ou m = max position
 */
public class CarPooling {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001];
        for (int[] trip : trips) {
            diff[trip[1]] += trip[0];
            diff[trip[2]] -= trip[0];
        }
        int current = 0;
        for (int change : diff) {
            current += change;
            if (current > capacity) return false;
        }
        return true;
    }
}
