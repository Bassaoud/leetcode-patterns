package com.leetcode.treedp;

import com.leetcode.common.TreeNode;

/**
 * LeetCode 543 — Diameter of Binary Tree (Tree DP variant)
 * https://leetcode.com/problems/diameter-of-binary-tree/
 *
 * Pattern : Tree DP (post-order)
 * Complexite : O(n) temps, O(h) espace
 */
public class DiameterOfBinaryTree {
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        int right = height(node.right);
        diameter = Math.max(diameter, left + right);
        return Math.max(left, right) + 1;
    }
}
