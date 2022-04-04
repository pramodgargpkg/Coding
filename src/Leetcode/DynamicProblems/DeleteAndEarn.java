package Leetcode.DynamicProblems;

public class DeleteAndEarn {
    public int deleteAndEarn(int[] nums) {
        int dp[] = new int[10005];
        int value[] = new int[10005];
        for (int x : nums) {
            value[x] += x;
        }

        dp[0] = value[0];
        dp[1] = Math.max(value[0], value[1]);
        for (int i = 2; i < value.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + value[i]);
        }
        return dp[10004];
    }
}
