package com.leetcode.bellmanfordfloyd;

import java.util.Arrays;

/**
 * LeetCode 787 — Cheapest Flights Within K Stops (Bellman-Ford)
 * https://leetcode.com/problems/cheapest-flights-within-k-stops/
 *
 * Pattern : Bellman-Ford (relaxation avec limite d'etapes)
 * Complexite : O(E * K) temps, O(V) espace
 */
public class CheapestFlightsBellmanFord {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] temp = prices.clone();
            for (int[] flight : flights) {
                int u = flight[0], v = flight[1], price = flight[2];
                if (prices[u] != Integer.MAX_VALUE && prices[u] + price < temp[v]) {
                    temp[v] = prices[u] + price;
                }
            }
            prices = temp;
        }
        return prices[dst] == Integer.MAX_VALUE ? -1 : prices[dst];
    }
}
