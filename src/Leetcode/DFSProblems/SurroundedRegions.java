//problem - https://leetcode.com/problems/surrounded-regions/
//submission1 = https://leetcode.com/submissions/detail/648237571/
//submisson2 - https://leetcode.com/submissions/detail/648268894/
package Leetcode.DFSProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SurroundedRegions {
    public void solve(char[][] board) {
        char[][] dup = board.clone();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'O' && !visited[i][j]) {
                    List<List<Integer>> vertices = new ArrayList<>();
                    boolean flag = dfs(board, vertices, visited, i, j);
                    if (!flag) {
                        for (List<Integer> points : vertices) {
                            int r = points.get(0);
                            int c = points.get(1);
                            board[r][c] = 'X';
                        }
                    }
                }

            }
        }
    }

    private boolean dfs(char[][] board, List<List<Integer>> vertices, boolean[][] visited, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) {
            return false;
        }

        //issue with code is.. it is returing from here itself. Not going to check inner board and mark connected nodes as visited.
        if ((i == 0 || i == board.length - 1) && board[i][j] == 'O') {
            return true;
        }

        if (j == 0 || j == board[0].length - 1 && board[i][j] == 'O') {
            return true;
        }

        visited[i][j] = true;
        vertices.add(new ArrayList<>(Arrays.asList(i, j)));
        int[][] d = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        for (int k = 0; k < 4; k++) {
            int r = i + d[k][0];
            int c = j + d[k][1];
            if (r >= 0 && r < board.length && c >= 0 && c < board[0].length && !visited[r][c] && board[r][c] == 'O') {
                return dfs(board, vertices, visited, r, c);
            }
        }


        return false;
    }

    //soln2
    public void solve2(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        if (rows == 0) {
            return;
        }

        //for first row and last row
        for (int i = 0; i < cols; i++) {
            if (board[0][i] == 'O') {
                dfs(board, 0, i);
            }

            if (board[rows - 1][i] == 'O') {
                dfs(board, rows - 1, i);
            }
        }

        //for first col and last col
        for (int i = 0; i < rows; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }

            if (board[i][cols - 1] == 'O') {
                dfs(board, i, cols - 1);
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }


    }

    private void dfs(char[][] board, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != 'O') {
            return;
        }

        board[i][j] = '#';
        int[][] d = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
        for (int k = 0; k < 4; k++) {
            int r = i + d[k][0];
            int c = j + d[k][1];
            dfs(board, r, c);
        }
    }

}
