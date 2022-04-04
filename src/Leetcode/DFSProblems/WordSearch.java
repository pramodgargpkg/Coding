package Leetcode.DFSProblems;

public class WordSearch {
//    class Pair {
//        int row;
//        int column;
//
//        Pair(int r, int c) {
//            row = r;
//            column = c;
//        }
//    }

    public boolean exist(char[][] board, String word) {
        int rows = board.length - 1;
        int cols = board[0].length - 1;
        boolean[][] visited = new boolean[rows + 1][cols + 1];
        for (int i = 0; i <= rows; i++) {
            for (int j = 0; j <= cols; j++) {
                if (helper(board, i, j, rows, cols, word, 0, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean helper(char[][] board, int x, int y, int rows, int cols, String word, int loc, boolean[][] visited) {
        boolean out = false;
        if (x < 0 || y < 0 || x > rows || y > cols) return false;
        if (visited[x][y]) return false; // Do not visit second time.
        if (word.charAt(loc) == board[x][y]) {
            visited[x][y] = true; // mark as visited.
            if (loc == word.length() - 1) return true;
            out = out || helper(board, x - 1, y, rows, cols, word, loc + 1, visited);
            out = out || helper(board, x + 1, y, rows, cols, word, loc + 1, visited);
            out = out || helper(board, x, y - 1, rows, cols, word, loc + 1, visited);
            out = out || helper(board, x, y + 1, rows, cols, word, loc + 1, visited);
            visited[x][y] = false; // mark as not visited.
            return out;
        }
        return false;

    }

}