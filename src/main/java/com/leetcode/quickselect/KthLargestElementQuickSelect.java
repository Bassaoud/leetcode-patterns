package com.leetcode.quickselect;

import java.util.Random;

/**
 * LeetCode 215 — Kth Largest Element (QuickSelect)
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Pattern : QuickSelect
 * Complexite : O(n) moyenne temps, O(n^2) pire cas, O(1) espace
 */
public class KthLargestElementQuickSelect {
    private Random rand = new Random();

    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private int quickSelect(int[] nums, int lo, int hi, int k) {
        if (lo == hi) return nums[lo];
        int pivotIdx = lo + rand.nextInt(hi - lo + 1);
        swap(nums, pivotIdx, hi);
        int pivot = nums[hi], i = lo;
        for (int j = lo; j < hi; j++) {
            if (nums[j] <= pivot) { swap(nums, i, j); i++; }
        }
        swap(nums, i, hi);
        if (i == k) return nums[i];
        else if (i < k) return quickSelect(nums, i + 1, hi, k);
        else return quickSelect(nums, lo, i - 1, k);
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i]; nums[i] = nums[j]; nums[j] = tmp;
    }
}
