package com.leetcode.cyclicsort;

/**
 * LeetCode 268 — Missing Number
 * https://leetcode.com/problems/missing-number/
 *
 * Pattern : Cyclic Sort
 * Complexite : O(n) temps, O(1) espace
 */
public class MissingNumber {
    public int missingNumber(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            if (nums[i] < nums.length && nums[i] != nums[nums[i]]) {
                swap(nums, i, nums[i]);
            } else {
                i++;
            }
        }
        for (i = 0; i < nums.length; i++) {
            if (nums[i] != i) return i;
        }
        return nums.length;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
