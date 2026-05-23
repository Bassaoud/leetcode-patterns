package com.leetcode.mergeintervals;

import java.util.Arrays;

/**
 * LeetCode 435 — Non-overlapping Intervals
 * https://leetcode.com/problems/non-overlapping-intervals/
 *
 * Pattern : Merge Intervals (Greedy: sort by end time)
 * Complexite : O(n log n) temps, O(1) espace
 */
public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int removed = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                removed++;
            } else {
                prevEnd = intervals[i][1];
            }
        }
        return removed;
    }
}
