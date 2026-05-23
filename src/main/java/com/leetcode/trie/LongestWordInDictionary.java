package com.leetcode.trie;

import java.util.Arrays;

/**
 * LeetCode 720 — Longest Word in Dictionary
 * https://leetcode.com/problems/longest-word-in-dictionary/
 *
 * Pattern : Trie + Sorting
 * Complexite : O(S) temps ou S = somme des longueurs de tous les mots
 */
public class LongestWordInDictionary {
    public String longestWord(String[] words) {
        Arrays.sort(words);
        TrieNode root = new TrieNode();
        String result = "";
        for (String word : words) {
            TrieNode node = root;
            boolean valid = true;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (node.children[idx] == null) {
                    if (i < word.length() - 1) valid = false;
                    node.children[idx] = new TrieNode();
                }
                node = node.children[idx];
                if (valid && i == word.length() - 1) node.isWord = true;
            }
            if (valid && word.length() > result.length()) result = word;
        }
        return result;
    }

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }
}
