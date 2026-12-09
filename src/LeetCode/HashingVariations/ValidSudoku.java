package LeetCode.HashingVariations;

import java.util.HashSet;

/*
https://leetcode.com/problems/valid-sudoku/description/
 */
public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        int rows = board[0].length;
        int columns = board.length;

        // rows and columns
        for (int i = 0; i < rows; i++) {
            HashSet<Character> rset = new HashSet<>();
            HashSet<Character> cset = new HashSet<>();
            for (int j = 0; j < columns; j++) {
                if (board[i][j] != '.') {
                    if (!rset.add(board[i][j]))
                        return false;
                }

                if (board[j][i] != '.') {
                    if (!cset.add(board[j][i]))
                        return false;
                }
            }
        }

        // 3*3
        for (int i = 0; i < rows; i += 3) {
            for (int j = 0; j < columns; j += 3) {
                if (!isUnique(board, i, j))
                    return false;
            }
        }

        return true;
    }

    private boolean isUnique(char[][] board, int startRow, int startCol) {

        HashSet<Character> set = new HashSet<>();
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] != '.') {
                    if (!set.add(board[i][j]))
                        return false;
                }
            }
        }
        return true;
    }
}
