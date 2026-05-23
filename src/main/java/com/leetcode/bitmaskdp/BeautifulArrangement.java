package com.leetcode.bitmaskdp;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 526 — Beautiful Arrangement
 * https://leetcode.com/problems/beautiful-arrangement/
 *
 * Pattern : Backtracking avec Bitmask DP
 * Complexite : O(n * 2^n) temps, O(2^n) espace
 */
public class BeautifulArrangement {
    public int countArrangement(int n) {
        Map<Integer, Integer> memo = new HashMap<>();
        return dfs(1, 0, n, memo);
    }

    private int dfs(int pos, int mask, int n, Map<Integer, Integer> memo) {
        if (pos > n) return 1;
        if (memo.containsKey(mask)) return memo.get(mask);
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if ((mask & (1 << i)) == 0 && (i % pos == 0 || pos % i == 0)) {
                count += dfs(pos + 1, mask | (1 << i), n, memo);
            }
        }
        memo.put(mask, count);
        return count;
    }
}
