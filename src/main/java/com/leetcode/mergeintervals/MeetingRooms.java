package com.leetcode.mergeintervals;

import java.util.Arrays;

/**
 * LeetCode 252 — Meeting Rooms (LintCode 920)
 * https://leetcode.com/problems/meeting-rooms/
 *
 * Pattern : Merge Intervals
 * Complexite : O(n log n) temps, O(1) espace
 */
public class MeetingRooms {
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }
        return true;
    }
}
