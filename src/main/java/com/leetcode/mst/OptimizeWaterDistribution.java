package com.leetcode.mst;

import java.util.Arrays;

/**
 * LeetCode 1168 — Optimize Water Distribution in a Village
 * https://leetcode.com/problems/optimize-water-distribution-in-a-village/
 *
 * Pattern : Kruskal's Algorithm (MST with Union-Find)
 * Complexite : O(E log E) temps, O(V + E) espace
 */
public class OptimizeWaterDistribution {
    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        // Add virtual node 0; wells become edges from 0 to each house
        int[][] edges = new int[wells.length + pipes.length][];
        for (int i = 0; i < wells.length; i++) {
            edges[i] = new int[]{0, i + 1, wells[i]};
        }
        System.arraycopy(pipes, 0, edges, wells.length, pipes.length);

        Arrays.sort(edges, (a, b) -> a[2] - b[2]);
        UnionFind uf = new UnionFind(n + 1);
        int cost = 0, edgesCount = 0;

        for (int[] edge : edges) {
            if (uf.union(edge[0], edge[1])) {
                cost += edge[2];
                edgesCount++;
                if (edgesCount == n) return cost;
            }
        }
        return cost;
    }

    private static class UnionFind {
        int[] parent;
        UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        boolean union(int x, int y) {
            int px = find(x), py = find(y);
            if (px == py) return false;
            parent[px] = py;
            return true;
        }
    }
}
