package com.leetcode.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 480 — Sliding Window Median
 * https://leetcode.com/problems/sliding-window-median/
 *
 * Pattern : Two Heaps + Lazy Removal
 * Complexite : O(n log k) temps, O(k) espace
 */
public class SlidingWindowMedian {
    public double[] medianSlidingWindow(int[] nums, int k) {
        MedianFinder finder = new MedianFinder();
        double[] result = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            finder.addNum(nums[i]);
            if (i >= k) {
                finder.remove(nums[i - k]);
            }
            if (i >= k - 1) {
                result[i - k + 1] = finder.findMedian();
            }
        }
        return result;
    }

    private static class MedianFinder {
        private PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
        private PriorityQueue<Integer> hi = new PriorityQueue<>();

        void addNum(int num) {
            lo.offer(num);
            hi.offer(lo.poll());
            if (lo.size() < hi.size()) lo.offer(hi.poll());
        }

        void remove(int num) {
            if (num <= lo.peek()) {
                lo.remove(num);
            } else {
                hi.remove(num);
            }
            balance();
        }

        private void balance() {
            if (lo.size() > hi.size() + 1) hi.offer(lo.poll());
            if (hi.size() > lo.size()) lo.offer(hi.poll());
        }

        double findMedian() {
            if (lo.size() > hi.size()) return lo.peek();
            return ((double) lo.peek() + hi.peek()) / 2.0;
        }
    }
}
