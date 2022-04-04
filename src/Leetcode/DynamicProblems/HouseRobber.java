//problem - https://leetcode.com/problems/house-robber/
//submission - https://leetcode.com/submissions/detail/637836972/
package Leetcode.DynamicProblems;

public class HouseRobber {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n==1){
            return nums[0];
        }
        if (n==2){
            return Math.max(nums[0],nums[1]);
        }
        int[][] dp = new int[n][2];
        dp[n-1][0] = 0;
        dp[n-1][1] = nums[n-1];
        for (int i=n-2;i>=0;i--){
            dp[i][0] = Math.max(dp[i+1][0],dp[i+1][1]);
            dp[i][1] = dp[i+1][0] + nums[i];
        }
        return Math.max(dp[0][0],dp[0][1]);
    }
}
