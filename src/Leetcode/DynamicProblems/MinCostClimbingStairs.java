//problem -https://leetcode.com/problems/min-cost-climbing-stairs/
//submission - https://leetcode.com/submissions/detail/637125206/
package Leetcode.DynamicProblems;

public class MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] arr = new int[n];
        arr[n - 1] = cost[n - 1];
        arr[n - 2] = cost[n - 2];
        for (int i = n - 3; i >= 0; i--) {
            arr[i] = Math.min(arr[i + 1], arr[i + 2]) + cost[i];
        }
        return Math.min(arr[0], arr[1]);
    }
}
