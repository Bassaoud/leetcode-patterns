package com.leetcode.statemachinedp;

/**
 * LeetCode 188 — Best Time to Buy and Sell Stock IV (at most k transactions)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * Pattern : State Machine DP
 * Complexite : O(n * k) temps, O(k) espace
 */
public class BestTimeToBuyAndSellStockIV {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n == 0 || k == 0) return 0;
        if (k >= n / 2) {
            int profit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
            }
            return profit;
        }
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        for (int i = 0; i <= k; i++) buy[i] = Integer.MIN_VALUE;
        for (int price : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - price);
                sell[j] = Math.max(sell[j], buy[j] + price);
            }
        }
        return sell[k];
    }
}
