//problem - https://leetcode.com/problems/number-of-provinces/
//submission - https://leetcode.com/submissions/detail/637992134/
package Leetcode.DFSProblems;

public class NumberOfProvinces {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        int n = isConnected.length;
        boolean[] isVisited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!isVisited[i]) {
                count++;
                bfs(i, isVisited, isConnected, n);
            }
        }
        return count;
    }

    private void bfs(int i, boolean[] isVisited, int[][] isConnected, int n) {
        for (int j = 0; j < n; j++) {
            if (!isVisited[j] && isConnected[i][j] == 1) {
                isVisited[j] = true;
                bfs(j, isVisited, isConnected, n);
            }
        }
    }
}
