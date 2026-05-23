package com.leetcode.twopointers;

/**
 * LeetCode 11 — Container With Most Water
 * https://leetcode.com/problems/container-with-most-water/
 *
 * Pattern : Two Pointers
 * Complexite : O(n) temps, O(1) espace
 */
public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int w = right - left;
            maxArea = Math.max(maxArea, h * w);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
