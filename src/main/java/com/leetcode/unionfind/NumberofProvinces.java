package com.leetcode.unionfind;

/**
 * LeetCode 547 — Number of Provinces
 * https://leetcode.com/problems/number-of-provinces/
 *
 * Pattern : Union Find
 * Complexite : O(n^2 * alpha(n)) temps, O(n) espace
 */
public class NumberofProvinces {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind uf = new UnionFind(n);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) uf.union(i, j);
            }
        }
        return uf.getCount();
    }

    private static class UnionFind {
        int[] parent;
        int count;

        UnionFind(int n) {
            parent = new int[n];
            count = n;
            for (int i = 0; i < n; i++) parent[i] = i;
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
