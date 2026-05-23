package com.leetcode.matrixmath;

/**
 * Count Primes — Sieve of Eratosthenes
 * https://leetcode.com/problems/count-primes/
 *
 * Pattern : Sieve (Mathematiques)
 * Complexite : O(n log log n) temps, O(n) espace
 */
public class SieveOfEratosthenes {
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] isComposite = new boolean[n];
        int count = 0;
        for (int i = 2; i * i < n; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j < n; j += i) {
                    isComposite[j] = true;
                }
            }
        }
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) count++;
        }
        return count;
    }
}
