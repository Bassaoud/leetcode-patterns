package com.leetcode.advancedbacktracking;

/**
 * LeetCode 37 — Sudoku Solver
 * https://leetcode.com/problems/sudoku-solver/
 *
 * Pattern : Advanced Backtracking
 * Complexite : O(9^(m*m)) worst case, ou m = cases vides
 */
public class SudokuSolver {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    private boolean solve(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    for (char d = '1'; d <= '9'; d++) {
                        if (isValid(board, r, c, d)) {
                            board[r][c] = d;
                            if (solve(board)) return true;
                            board[r][c] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char d) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == d || board[i][col] == d) return false;
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == d) return false;
        }
        return true;
    }
}
