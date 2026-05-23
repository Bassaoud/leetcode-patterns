package com.leetcode.gridbfs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 1091 — Shortest Path in Binary Matrix
 * https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
 * Pattern : Grid BFS
 * Complexite : O(n^2) temps, O(n^2) espace
 */
public class ShortestPathInBinaryMatrix {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, 1});
        grid[0][0] = 1;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            if (cur[0] == n - 1 && cur[1] == n - 1) return cur[2];
            for (int[] d : dirs) {
                int x = cur[0] + d[0], y = cur[1] + d[1];
                if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 0) {
                    grid[x][y] = 1;
                    queue.offer(new int[]{x, y, cur[2] + 1});
                }
            }
        }
        return -1;
    }
}
