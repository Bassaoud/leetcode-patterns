package com.leetcode.binarysearch;

/**
 * LeetCode 704 — Binary Search
 * https://leetcode.com/problems/binary-search/
 *
 * Pattern : Modified Binary Search
 * Complexite : O(log n) temps, O(1) espace
 */
public class BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
