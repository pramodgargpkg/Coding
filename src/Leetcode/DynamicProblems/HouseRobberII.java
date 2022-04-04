package Leetcode.DynamicProblems;

public class HouseRobberII {
    public int rob(int[] nums) {
        int n = nums.length;
        int[][]dp = new int[n+1][2];
        dp[1][0] = nums[0]; // it means we rob the first house as we didn't rob the last one.
        // dp[1][1] is 0 since we can't rob the first house in case we rob the last one.
        for(int i=2;i<=n;i++){
            for(int j=0;j<=1;j++){
                if(i==n && j==0){
                    // we are not robbing the last house. We are interested in the profit so far, so update the current state with the previous state value.
                    dp[i][j]=dp[i-1][j];
                }else{
                    dp[i][j]=Math.max(nums[i-1]+dp[i-2][j], dp[i-1][j]);
                }
            }
        }
        return Math.max(dp[n][0], dp[n][1]); // Max profit by robbing or not robbing the last house.
    }
}
