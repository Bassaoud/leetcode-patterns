package com.leetcode.treedp;

import com.leetcode.common.TreeNode;

/**
 * LeetCode 337 — House Robber III
 * https://leetcode.com/problems/house-robber-iii/
 *
 * Pattern : Tree DP (post-order, return multiple states)
 * Complexite : O(n) temps, O(h) espace
 */
public class HouseRobberIII {
    public int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0], res[1]);
    }

    private int[] dfs(TreeNode node) {
        if (node == null) return new int[2];
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        int rob = node.val + left[1] + right[1];
        int notRob = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[]{rob, notRob};
    }
}
