package com.leetcode.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 295 — Find Median from Data Stream
 * https://leetcode.com/problems/find-median-from-data-stream/
 *
 * Pattern : Two Heaps
 * Complexite : O(log n) par addNum, O(1) findMedian
 */
public class FindMedianFromDataStream {
    private PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
    private PriorityQueue<Integer> hi = new PriorityQueue<>();

    public void addNum(int num) {
        lo.offer(num);
        hi.offer(lo.poll());
        if (lo.size() < hi.size()) {
            lo.offer(hi.poll());
        }
    }

    public double findMedian() {
        if (lo.size() > hi.size()) return lo.peek();
        return (lo.peek() + hi.peek()) / 2.0;
    }
}
