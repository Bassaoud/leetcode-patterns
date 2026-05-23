package com.leetcode.knapsack;

/**
 * LeetCode 494 — Target Sum
 * https://leetcode.com/problems/target-sum/
 *
 * Pattern : 0/1 Knapsack (DP)
 * Complexite : O(n * sum) temps, O(sum) espace
 */
public class TargetSum {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum < Math.abs(target) || (sum + target) % 2 != 0) return 0;
        int s = (sum + target) / 2;
        int[] dp = new int[s + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int w = s; w >= num; w--) {
                dp[w] += dp[w - num];
            }
        }
        return dp[s];
    }
}
