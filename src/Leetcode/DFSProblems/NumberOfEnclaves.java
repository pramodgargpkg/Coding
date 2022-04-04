//problem - https://leetcode.com/problems/number-of-enclaves/
//submission - https://leetcode.com/submissions/detail/649301744/
package Leetcode.DFSProblems;

public class NumberOfEnclaves {
    public int numEnclaves(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        if (rows == 0) {
            return 0;
        }

        //for first row and last row
        for (int i = 0; i < cols; i++) {
            if (board[0][i] == 1) {
                dfs(board, 0, i);
            }

            if (board[rows - 1][i] == 1) {
                dfs(board, rows - 1, i);
            }
        }

        //for first col and last col
        for (int i = 0; i < rows; i++) {
            if (board[i][0] == 1) {
                dfs(board, i, 0);
            }

            if (board[i][cols - 1] == 1) {
                dfs(board, i, cols - 1);
            }
        }
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int[][] board, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != 1) {
            return;
        }

        board[i][j] = -1;
        int[][] d = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        for (int k = 0; k < 4; k++) {
            int r = i + d[k][0];
            int c = j + d[k][1];
            dfs(board, r, c);
        }
    }
}
