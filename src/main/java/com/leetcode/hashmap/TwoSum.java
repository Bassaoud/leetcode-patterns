package com.leetcode.hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1 — Two Sum
 * https://leetcode.com/problems/two-sum/
 *
 * Pattern : HashMap O(1) lookup
 * Complexite : O(n) temps, O(n) espace
 */
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}
