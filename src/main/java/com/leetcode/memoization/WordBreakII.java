package com.leetcode.memoization;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 140 — Word Break II
 * https://leetcode.com/problems/word-break-ii/
 *
 * Pattern : Recursion with Memoization (Top-Down DP)
 * Complexite : O(2^n) worst case, O(n^2) with memo
 */
public class WordBreakII {
    private Map<Integer, List<String>> memo = new HashMap<>();
    private Set<String> wordSet;

    public List<String> wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        return dfs(s, 0);
    }

    private List<String> dfs(String s, int start) {
        if (memo.containsKey(start)) return memo.get(start);
        List<String> result = new ArrayList<>();
        if (start == s.length()) {
            result.add("");
            memo.put(start, result);
            return result;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (wordSet.contains(word)) {
                List<String> rest = dfs(s, end);
                for (String r : rest) {
                    result.add(word + (r.isEmpty() ? "" : " ") + r);
                }
            }
        }
        memo.put(start, result);
        return result;
    }
}
