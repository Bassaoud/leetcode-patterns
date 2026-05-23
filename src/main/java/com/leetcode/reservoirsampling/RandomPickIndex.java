package com.leetcode.reservoirsampling;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * LeetCode 398 — Random Pick Index
 * https://leetcode.com/problems/random-pick-index/
 *
 * Pattern : Reservoir Sampling (for targets with multiple indices)
 * Complexite : O(n) preprocessing, O(k) par pick ou k = nombre d'occurrences
 */
public class RandomPickIndex {
    private int[] nums;
    private Random rand;

    public RandomPickIndex(int[] nums) {
        this.nums = nums;
        this.rand = new Random();
    }

    public int pick(int target) {
        int result = -1, count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                count++;
                if (rand.nextInt(count) == 0) result = i;
            }
        }
        return result;
    }
}
