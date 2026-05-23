package com.leetcode.gridbfs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 200 — Number of Islands (BFS approach)
 * https://leetcode.com/problems/number-of-islands/
 *
 * Pattern : Grid BFS (DFS/BFS for connected components)
 * Complexite : O(m * n) temps, O(min(m, n)) espace
 */
public class NumberofIslandsBFS {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length, count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[]{i, j});
                    grid[i][j] = '0';
                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        for (int[] d : dirs) {
                            int x = cur[0] + d[0], y = cur[1] + d[1];
                            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == '1') {
                                grid[x][y] = '0';
                                queue.offer(new int[]{x, y});
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
