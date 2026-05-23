package com.leetcode.sweepline;

import java.util.Arrays;

/**
 * LeetCode 253 — Meeting Rooms II
 * https://leetcode.com/problems/meeting-rooms-ii/
 *
 * Pattern : Sweep Line
 * Complexite : O(n log n) temps, O(n) espace
 */
public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] start = new int[n], end = new int[n];
        for (int i = 0; i < n; i++) {
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int rooms = 0, endPtr = 0;
        for (int s : start) {
            if (s < end[endPtr]) rooms++;
            else endPtr++;
        }
        return rooms;
    }
}
