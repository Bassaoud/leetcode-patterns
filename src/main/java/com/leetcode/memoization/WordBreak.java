package com.leetcode.memoization;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 139 — Word Break
 * https://leetcode.com/problems/word-break/
 *
 * Pattern : Recursion with Memoization (Top-Down DP)
 * Complexite : O(n^2) temps, O(n) espace
 */
public class WordBreak {
    private Map<Integer, Boolean> memo = new HashMap<>();
    private Set<String> wordSet;

    public boolean wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        return dfs(s, 0);
    }

    private boolean dfs(String s, int start) {
        if (start == s.length()) return true;
        if (memo.containsKey(start)) return memo.get(start);
        for (int end = start + 1; end <= s.length(); end++) {
            if (wordSet.contains(s.substring(start, end)) && dfs(s, end)) {
                memo.put(start, true);
                return true;
            }
        }
        memo.put(start, false);
        return false;
    }
}
