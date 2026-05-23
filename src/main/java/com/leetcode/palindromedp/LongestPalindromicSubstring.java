package com.leetcode.palindromedp;

/**
 * LeetCode 5 — Longest Palindromic Substring
 * https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Pattern : Palindrome DP (Expand Around Center)
 * Complexite : O(n^2) temps, O(1) espace
 */
public class LongestPalindromicSubstring {
    private int start = 0, maxLen = 0;

    public String longestPalindrome(String s) {
        for (int i = 0; i < s.length(); i++) {
            expandAroundCenter(s, i, i);       // odd length
            expandAroundCenter(s, i, i + 1);   // even length
        }
        return s.substring(start, start + maxLen);
    }

    private void expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        int len = right - left - 1;
        if (len > maxLen) {
            maxLen = len;
            start = left + 1;
        }
    }
}
