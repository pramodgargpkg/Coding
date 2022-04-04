package Leetcode.DynamicProblems;

import java.util.Arrays;

public class CombinationSumIV {
    public int combinationSum4(int[] nums, int target) {
        Arrays.sort(nums);
        if (target == 0) {
            return 1;
        }
        int[] dp = new int[target + 1];
        Arrays.fill(dp, 0);
        dp[0] = 1;
        for (int i = 1; i <= target; i++) {
            int ways = 0;
            for (int j = 0; j < nums.length; j++) {
                if (i - nums[j] >= 0) {
                    ways += (dp[i - nums[j]]);
                }
            }
            dp[i] = ways;
        }
        return dp[target];
    }

    public int sol2(int[] nums,int target){
        Arrays.sort(nums);
        if (target == 0) {
            return 1;
        }
        int[] dp = new int[target + 1];
        Arrays.fill(dp, 0);
        dp[0] = 1;
        for (int j = 0; j < nums.length; j++) {
            for (int i = 1; i <= target; i++) {
                if (i - nums[j] == 0) {
                    dp[i] += 1;
                } else if (i - nums[j] > 0) {
                    dp[i] += (2 * dp[i - nums[j]]);
                }
            }
        }

        return dp[target];

    }
}
