package com.leetcode.mst;

import java.util.PriorityQueue;

/**
 * LeetCode 1135 — Connecting Cities With Minimum Cost
 * https://leetcode.com/problems/connecting-cities-with-minimum-cost/
 *
 * Pattern : Prim's Algorithm (MST)
 * Complexite : O(E log V) temps, O(V + E) espace
 */
public class ConnectingCitiesWithMinimumCost {
    public int minimumCost(int n, int[][] connections) {
        boolean[] visited = new boolean[n + 1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[]{1, 0});
        int cost = 0, connected = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int city = cur[0], w = cur[1];
            if (visited[city]) continue;
            visited[city] = true;
            cost += w;
            connected++;
            if (connected == n) return cost;

            for (int[] conn : connections) {
                if (conn[0] == city && !visited[conn[1]]) pq.offer(new int[]{conn[1], conn[2]});
                if (conn[1] == city && !visited[conn[0]]) pq.offer(new int[]{conn[0], conn[2]});
            }
        }
        return connected == n ? cost : -1;
    }
}
