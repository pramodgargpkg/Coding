//problem - https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/
//submission -
package Leetcode.DynamicProblems;

public class DeliveringBoxesFromStorageToPorts {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.length;
        int[][][] dp = new int[n][n][3];
        for (int i = 0; i < n; i++) {
            dp[i][i][0] = boxes[i][1]; //weight
            dp[i][i][1] = 1; //no of boxes
            dp[i][i][2] = 2; //trips for i to i
        }

        for (int len = 2; len <= n; len++) {
            //if weight < maxWeight and boxes < maxBoxes
            //then check if trips are getting reduced - by checking port
            for (int i = 0; i < n - len + 1; i++) {
                int j = i + len -1;
                int k = j +len-1;


            }

        }

        return dp[0][n - 1][2];
    }
}
