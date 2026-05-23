package com.leetcode.subsets;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 39 — Combination Sum
 * https://leetcode.com/problems/combination-sum/
 *
 * Pattern : Backtracking
 * Complexite : O(n^(T/S)) temps ou T=cible, S=plus petit element
 */
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), candidates, target, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> res, List<Integer> temp, int[] candidates, int remaining, int start) {
        if (remaining == 0) {
            res.add(new ArrayList<>(temp));
            return;
        }
        if (remaining < 0) return;
        for (int i = start; i < candidates.length; i++) {
            temp.add(candidates[i]);
            backtrack(res, temp, candidates, remaining - candidates[i], i);
            temp.remove(temp.size() - 1);
        }
    }
}
