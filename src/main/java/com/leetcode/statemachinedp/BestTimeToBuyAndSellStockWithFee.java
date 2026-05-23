package com.leetcode.statemachinedp;

/**
 * LeetCode 714 — Best Time to Buy and Sell Stock with Transaction Fee
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
 *
 * Pattern : State Machine DP (2 states: cash, hold)
 * Complexite : O(n) temps, O(1) espace
 */
public class BestTimeToBuyAndSellStockWithFee {
    public int maxProfit(int[] prices, int fee) {
        int cash = 0, hold = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            cash = Math.max(cash, hold + prices[i] - fee);
            hold = Math.max(hold, cash - prices[i]);
        }
        return cash;
    }
}
