package com.leetcode.binarysearch;

/**
 * LeetCode 162 — Find Peak Element
 * https://leetcode.com/problems/find-peak-element/
 *
 * Pattern : Modified Binary Search
 * Complexite : O(log n) temps, O(1) espace
 */
public class FindPeakElement {
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
