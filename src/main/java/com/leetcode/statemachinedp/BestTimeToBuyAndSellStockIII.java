package com.leetcode.statemachinedp;

/**
 * LeetCode 123 — Best Time to Buy and Sell Stock III (at most 2 transactions)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 *
 * Pattern : State Machine DP
 * Complexite : O(n) temps, O(1) espace
 */
public class BestTimeToBuyAndSellStockIII {
    public int maxProfit(int[] prices) {
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }
}
