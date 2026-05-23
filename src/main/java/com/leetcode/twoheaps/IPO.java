package com.leetcode.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 502 — IPO
 * https://leetcode.com/problems/ipo/
 *
 * Pattern : Two Heaps + Greedy
 * Complexite : O(n log n) temps, O(n) espace
 */
public class IPO {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        // Min-heap for capital (projects we can't afford yet)
        PriorityQueue<int[]> minCapital = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // Max-heap for profits (projects we can afford)
        PriorityQueue<Integer> maxProfit = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            minCapital.offer(new int[]{capital[i], profits[i]});
        }

        for (int i = 0; i < k; i++) {
            while (!minCapital.isEmpty() && minCapital.peek()[0] <= w) {
                maxProfit.offer(minCapital.poll()[1]);
            }
            if (maxProfit.isEmpty()) break;
            w += maxProfit.poll();
        }
        return w;
    }
}
