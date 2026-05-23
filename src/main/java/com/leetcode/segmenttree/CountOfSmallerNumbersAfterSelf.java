package com.leetcode.segmenttree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * LeetCode 315 — Count of Smaller Numbers After Self
 * https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 *
 * Pattern : Fenwick Tree (BIT) with coordinate compression
 * Complexite : O(n log n) temps, O(n) espace
 */
public class CountOfSmallerNumbersAfterSelf {
    public List<Integer> countSmaller(int[] nums) {
        // Coordinate compression
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int[] ranks = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ranks[i] = java.util.Arrays.binarySearch(sorted, nums[i]) + 2; // 1-indexed
        }

        FenwickTree bit = new FenwickTree(sorted.length + 2);
        List<Integer> result = new ArrayList<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            result.add(bit.query(ranks[i] - 1));
            bit.update(ranks[i], 1);
        }
        Collections.reverse(result);
        return result;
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
