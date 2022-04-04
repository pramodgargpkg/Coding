//problem - https://leetcode.com/problems/number-of-islands/
//submission - https://leetcode.com/submissions/detail/637914896/
package Leetcode.DFSProblems;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int ans = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1' && visited[i][j] == false) {
                    ans++;
                    dfs(visited, grid, rows, cols, i, j);
                }
            }
        }
        return ans;
    }

    private void dfs(boolean[][] visited, char[][] grid, int rows, int cols, int i, int j) {
        if (i < 0 || i >= rows || j < 0 || j >= cols || visited[i][j] || grid[i][j] != '1') {
            return;
        }
        visited[i][j] = true;
        dfs(visited, grid, rows, cols, i + 1, j);
        dfs(visited, grid, rows, cols, i - 1, j);
        dfs(visited, grid, rows, cols, i, j + 1);
        dfs(visited, grid, rows, cols, i, j - 1);
    }
}
