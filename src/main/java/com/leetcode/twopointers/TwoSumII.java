package com.leetcode.twopointers;

/**
 * LeetCode 167 — Two Sum II - Input Array Is Sorted
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 *
 * Pattern : Two Pointers
 * Complexite : O(n) temps, O(1) espace
 */
public class TwoSumII {
    /**
     * Find two numbers in a sorted array that add up to target.
     * Returns 1-indexed positions.
     */
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
}
