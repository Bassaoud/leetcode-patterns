package com.leetcode.advancedbacktracking;

/**
 * LeetCode 79 — Word Search
 * https://leetcode.com/problems/problems/word-search/
 *
 * Pattern : Advanced Backtracking (grid)
 * Complexite : O(m * n * 4^L) temps ou L = longueur du mot
 */
public class WordSearch {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (backtrack(board, word, 0, i, j)) return true;
            }
        }
        return false;
    }

    private boolean backtrack(char[][] board, String word, int idx, int r, int c) {
        if (idx == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx))
            return false;
        char tmp = board[r][c];
        board[r][c] = '#';
        boolean found = backtrack(board, word, idx + 1, r + 1, c)
                     || backtrack(board, word, idx + 1, r - 1, c)
                     || backtrack(board, word, idx + 1, r, c + 1)
                     || backtrack(board, word, idx + 1, r, c - 1);
        board[r][c] = tmp;
        return found;
    }
}
