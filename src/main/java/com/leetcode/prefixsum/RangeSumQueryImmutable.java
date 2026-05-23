package com.leetcode.prefixsum;

/**
 * LeetCode 303 — Range Sum Query - Immutable
 * https://leetcode.com/problems/range-sum-query-immutable/
 *
 * Pattern : Prefix Sum
 * Complexite : O(n) preprocessing, O(1) par requete
 */
public class RangeSumQueryImmutable {
    private int[] prefix;

    public RangeSumQueryImmutable(int[] nums) {
        prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}
