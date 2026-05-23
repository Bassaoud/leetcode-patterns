package com.leetcode.segmenttree;

/**
 * LeetCode 307 — Range Sum Query - Mutable
 * https://leetcode.com/problems/range-sum-query-mutable/
 *
 * Pattern : Segment Tree / Fenwick Tree (BIT)
 * Complexite : O(log n) update et query
 */
public class RangeSumQueryMutable {
    private FenwickTree bit;
    private int[] nums;

    public RangeSumQueryMutable(int[] nums) {
        this.nums = nums.clone();
        bit = new FenwickTree(nums.length);
        for (int i = 0; i < nums.length; i++) bit.update(i + 1, nums[i]);
    }

    public void update(int index, int val) {
        int diff = val - nums[index];
        bit.update(index + 1, diff);
        nums[index] = val;
    }

    public int sumRange(int left, int right) {
        return bit.query(right + 1) - bit.query(left);
    }

    private static class FenwickTree {
        int[] tree;
        int n;

        FenwickTree(int n) {
            this.n = n;
            tree = new int[n + 1];
        }

        void update(int i, int delta) {
            for (; i <= n; i += i & -i) tree[i] += delta;
        }

        int query(int i) {
            int sum = 0;
            for (; i > 0; i -= i & -i) sum += tree[i];
            return sum;
        }
    }
}
