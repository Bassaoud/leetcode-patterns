package com.leetcode.greedy;

import java.util.Arrays;

/**
 * LeetCode 435 — Non-overlapping Intervals (Greedy approach)
 * https://leetcode.com/problems/non-overlapping-intervals/
 *
 * Pattern : Greedy (sort by end time)
 * Complexite : O(n log n) temps, O(1) espace
 */
public class NonOverlappingIntervalsGreedy {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int kept = 1;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= prevEnd) {
                kept++;
                prevEnd = intervals[i][1];
            }
        }
        return intervals.length - kept;
    }
}
