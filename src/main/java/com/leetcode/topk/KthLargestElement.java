package com.leetcode.topk;

import java.util.PriorityQueue;

/**
 * LeetCode 215 — Kth Largest Element in an Array
 * https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Pattern : Top K Elements (Min-Heap)
 * Complexite : O(n log k) temps, O(k) espace
 */
public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}
