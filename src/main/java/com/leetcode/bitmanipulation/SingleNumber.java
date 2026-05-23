package com.leetcode.bitmanipulation;

/**
 * LeetCode 136 — Single Number
 * https://leetcode.com/problems/single-number/
 *
 * Pattern : Bit Manipulation (XOR)
 * Complexite : O(n) temps, O(1) espace
 */
public class SingleNumber {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) result ^= num;
        return result;
    }
}
