//problem - https://leetcode.com/problems/partition-equal-subset-sum/
//submission - https://leetcode.com/submissions/detail/650645470/
//submission2 - https://leetcode.com/submissions/detail/650646887/
package Leetcode.DynamicProblems;

import java.util.Arrays;

public class PartitionEqualSubsetSum {
    public boolean canPartition(int[] nums) {
        Arrays.sort(nums);
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if (sum % 2 == 1) {
            return false;
        }

        int targetSum = sum / 2;

        boolean[] dp = new boolean[targetSum + 1];
        Arrays.fill(dp, false);
        dp[0] = true;
        for (int i = 0; i < nums.length; i++) {
            for (int j = targetSum; j >= 1; j--) {
                if (j >= nums[i]) {
                    dp[j] = dp[j] | dp[j - nums[i]];
                }
            }
            if (dp[targetSum]) {
                return true;
            }
        }
        return dp[targetSum];
    }

    private boolean sol2(int[] nums) {
        int sum = 0;
        for(int num: nums) sum+=num;
        if(sum%2!=0) return false;
        sum = sum/2;
        boolean[][] dp = new boolean[nums.length+1][sum+1];
        for(int i = 0;i<=sum;i++) dp[0][i] = false;
        for(int i = 0;i<=nums.length;i++) dp[i][0] = true;
        for(int i = 1;i<=nums.length;i++){
            for(int j = 1;j<=sum;j++){
                dp[i][j] = dp[i-1][j];
                if(!dp[i][j]){
                    int val =  nums[i -1];
                    if(j>=val) dp[i][j] = dp[i-1][j-val];
                }
            }
            if(dp[i][sum]) return true;
        }
        return dp[nums.length][sum];
    }


}
