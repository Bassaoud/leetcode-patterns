package com.leetcode.matrixmath;

/**
 * LeetCode 48 — Rotate Image (90 degrees clockwise)
 * https://leetcode.com/problems/rotate-image/
 *
 * Pattern : Matrix manipulation (transpose + reverse)
 * Complexite : O(n^2) temps, O(1) espace
 */
public class RotateImage {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                swap(matrix, i, j, j, i);
            }
        }
        // Reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                swap(matrix, i, j, i, n - 1 - j);
            }
        }
    }

    private void swap(int[][] m, int r1, int c1, int r2, int c2) {
        int tmp = m[r1][c1];
        m[r1][c1] = m[r2][c2];
        m[r2][c2] = tmp;
    }
}
