package com.leetcode.slidingwindow;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 239 — Sliding Window Maximum
 * https://leetcode.com/problems/sliding-window-maximum/
 *
 * Pattern : Sliding Window + Monotonic Deque
 * Complexite : O(n) temps, O(k) espace
 */
public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 0) return new int[0];
        int[] result = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
}
