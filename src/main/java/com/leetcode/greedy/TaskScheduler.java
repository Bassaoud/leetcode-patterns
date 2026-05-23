package com.leetcode.greedy;

import java.util.Arrays;

/**
 * LeetCode 621 — Task Scheduler
 * https://leetcode.com/problems/task-scheduler/
 *
 * Pattern : Greedy + Counting
 * Complexite : O(n) temps, O(1) espace (26 lettres)
 */
public class TaskScheduler {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char task : tasks) freq[task - 'A']++;
        Arrays.sort(freq);
        int maxFreq = freq[25] - 1;
        int idleSlots = maxFreq * n;
        for (int i = 24; i >= 0 && freq[i] > 0; i--) {
            idleSlots -= Math.min(freq[i], maxFreq);
        }
        return idleSlots > 0 ? tasks.length + idleSlots : tasks.length;
    }
}
