package com.leetcode.prefixsum;

/**
 * LeetCode 1109 — Corporate Flight Bookings
 * https://leetcode.com/problems/corporate-flight-bookings/
 *
 * Pattern : Difference Array / Prefix Sum
 * Complexite : O(n + m) temps, O(n) espace
 */
public class CorporateFlightBookings {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n + 1];
        for (int[] booking : bookings) {
            diff[booking[0] - 1] += booking[2];
            diff[booking[1]] -= booking[2];
        }
        int[] result = new int[n];
        result[0] = diff[0];
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] + diff[i];
        }
        return result;
    }
}
