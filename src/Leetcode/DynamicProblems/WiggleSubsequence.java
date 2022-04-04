//problem - https://leetcode.com/problems/wiggle-subsequence/
//submission1 - https://leetcode.com/submissions/detail/649110373/
//submission2 - https://leetcode.com/submissions/detail/649113592/
package Leetcode.DynamicProblems;

public class WiggleSubsequence {
    public int wiggleMaxLength(int[] nums) {
        int[][] dp = new int[nums.length][2];
        dp[0][0] = 1; //increase
        dp[0][1] = 1; //decrease
        int ans = 1;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i][0] = Math.max(dp[i][0], dp[j][1] + 1);
                } else if (nums[i] < nums[j]) {
                    dp[i][1] = Math.max(dp[i][1], dp[j][0] + 1);
                }
            }
            ans = Math.max(ans, Math.max(dp[i][0], dp[i][1]));
        }
        return ans;
    }

    public int wiggleMaxLength2(int[] nums) {
        int increase = 1, decrease = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                increase = decrease + 1;
            } else if (nums[i] < nums[i - 1]) {
                decrease = increase + 1;
            }
        }

        return Math.max(increase, decrease);
    }

}
