package com.leetcode.bitmanipulation;

/**
 * LeetCode 191 — Number of 1 Bits (Hamming Weight)
 * https://leetcode.com/problems/number-of-1-bits/
 *
 * Pattern : Bit Manipulation (Brian Kernighan's Algorithm)
 * Complexite : O(1) temps (max 32 bits), O(1) espace
 */
public class NumberOfOneBits {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // removes the lowest set bit
            count++;
        }
        return count;
    }
}
