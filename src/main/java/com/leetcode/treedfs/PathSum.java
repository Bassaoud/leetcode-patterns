package com.leetcode.treedfs;

import com.leetcode.common.TreeNode;

/**
 * LeetCode 112 — Path Sum
 * https://leetcode.com/problems/path-sum/
 *
 * Pattern : Tree DFS
 * Complexite : O(n) temps, O(h) espace (h = hauteur)
 */
public class PathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null) return root.val == targetSum;
        return hasPathSum(root.left, targetSum - root.val)
            || hasPathSum(root.right, targetSum - root.val);
    }
}
