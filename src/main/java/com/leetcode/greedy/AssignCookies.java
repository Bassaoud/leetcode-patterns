package com.leetcode.greedy;

import java.util.Arrays;

/**
 * LeetCode 455 — Assign Cookies
 * https://leetcode.com/problems/assign-cookies/
 *
 * Pattern : Greedy
 * Complexite : O(n log n + m log m) temps, O(1) espace
 */
public class AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0, cookie = 0;
        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) child++;
            cookie++;
        }
        return child;
    }
}
