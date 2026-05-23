package com.leetcode.statemachinedp;

/**
 * LeetCode 121 — Best Time to Buy and Sell Stock (1 transaction)
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * Pattern : State Machine DP
 * Complexite : O(n) temps, O(1) espace
 */
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) minPrice = price;
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }
}
