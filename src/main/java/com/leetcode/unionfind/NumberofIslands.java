package com.leetcode.unionfind;

/**
 * LeetCode 200 — Number of Islands
 * https://leetcode.com/problems/number-of-islands/
 *
 * Pattern : Union Find (DFS alternative)
 * Complexite : O(m * n * alpha(m*n)) temps, O(m * n) espace
 */
public class NumberofIslands {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        UnionFind uf = new UnionFind(grid);
        int[][] dirs = {{0, 1}, {1, 0}};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    for (int[] d : dirs) {
                        int x = i + d[0], y = j + d[1];
                        if (x < m && y < n && grid[x][y] == '1') {
                            uf.union(i * n + j, x * n + y);
                        }
                    }
                }
            }
        }
        return uf.getCount();
    }

    private static class UnionFind {
        int[] parent;
        int count;

        UnionFind(char[][] grid) {
            int m = grid.length, n = grid[0].length;
            parent = new int[m * n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == '1') {
                        parent[i * n + j] = i * n + j;
                        count++;
                    }
                }
            }
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        void union(int x, int y) {
            int px = find(x), py = find(y);
            if (px != py) { parent[px] = py; count--; }
        }

        int getCount() { return count; }
    }
}
