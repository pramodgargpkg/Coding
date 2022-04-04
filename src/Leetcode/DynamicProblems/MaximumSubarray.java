package Leetcode.DynamicProblems;

public class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int ans = nums[0];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum < 0) {
                sum = 0;
            }
            ans = Math.max(ans, sum);
        }
        int temp = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= 0) {
                return ans;
            } else {
                temp = Math.max(temp, nums[i]);
            }
        }
        return temp;
    }
}
