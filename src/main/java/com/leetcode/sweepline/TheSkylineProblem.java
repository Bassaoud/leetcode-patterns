package com.leetcode.sweepline;

import java.util.*;

/**
 * LeetCode 218 — The Skyline Problem
 * https://leetcode.com/problems/the-skyline-problem/
 *
 * Pattern : Sweep Line + PriorityQueue
 * Complexite : O(n log n) temps, O(n) espace
 */
public class TheSkylineProblem {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();
        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2], b[1]});  // start: negative height
            events.add(new int[]{b[1], b[2], 0});       // end: positive height
        }
        events.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : Integer.compare(a[1], b[1]));

        List<List<Integer>> result = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.offer(0);
        int prevHeight = 0;

        for (int[] event : events) {
            int x = event[0], h = event[1], end = event[2];
            if (h < 0) {
                pq.offer(-h); // building starts
            } else {
                pq.remove(h); // building ends
            }
            int maxHeight = pq.peek();
            if (maxHeight != prevHeight) {
                result.add(List.of(x, maxHeight));
                prevHeight = maxHeight;
            }
        }
        return result;
    }
}
