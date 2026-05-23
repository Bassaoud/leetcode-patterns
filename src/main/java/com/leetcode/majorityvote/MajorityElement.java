package com.leetcode.majorityvote;

/**
 * LeetCode 169 — Majority Element
 * https://leetcode.com/problems/majority-element/
 *
 * Pattern : Boyer-Moore Majority Vote
 * Complexite : O(n) temps, O(1) espace
 */
public class MajorityElement {
    public int majorityElement(int[] nums) {
        int candidate = nums[0], count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }
}
