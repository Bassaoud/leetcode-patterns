package com.leetcode.statemachinedp;

/**
 * LeetCode 122 — Best Time to Buy and Sell Stock II (unlimited transactions)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * Pattern : State Machine DP / Greedy
 * Complexite : O(n) temps, O(1) espace
 */
public class BestTimeToBuyAndSellStockII {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }
}
