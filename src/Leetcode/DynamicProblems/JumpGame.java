package Leetcode.DynamicProblems;

public class JumpGame {
    public boolean canJump(int[] nums) {
        boolean dp[] = new boolean[nums.length];
        dp[0] = true;
        for (int i = 0; i < nums.length; i++) {
            int temp = nums[i];
            if (dp[nums.length - 1]) {
                return true;
            }
            if (dp[i]) {
                for (int k = i; k <= temp + i && k < nums.length; k++) {
                    dp[k] = true;
                }
            }
        }
        return dp[nums.length - 1];
    }
}
