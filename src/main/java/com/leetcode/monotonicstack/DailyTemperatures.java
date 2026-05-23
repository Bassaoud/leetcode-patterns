package com.leetcode.monotonicstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 739 — Daily Temperatures
 * https://leetcode.com/problems/daily-temperatures/
 *
 * Pattern : Monotonic Stack
 * Complexite : O(n) temps, O(n) espace
 */
public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int idx = stack.pop();
                result[idx] = i - idx;
            }
            stack.push(i);
        }
        return result;
    }
}
