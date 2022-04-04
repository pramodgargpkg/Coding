package Leetcode.DynamicProblems;

public class ArithmeticSlices {
    public int numberOfArithmeticSlices(int[] nums) {
        int ans = 0;
        if (nums.length < 3) {
            return ans;
        }
        int prev = 0, curr = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i - 1] - nums[i] == nums[i] - nums[i + 1]) {
                curr = prev + 1;
                prev = curr;
                ans += curr;
            } else {
                prev = 0;
            }
        }
        return ans;

    }
}
