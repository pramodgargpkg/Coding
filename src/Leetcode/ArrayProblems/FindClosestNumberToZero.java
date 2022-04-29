package Leetcode.ArrayProblems;

import java.util.Arrays;

public class FindClosestNumberToZero {
    public int findClosestNumber(int[] nums) {
        Arrays.sort(nums);
        int diff = Integer.MAX_VALUE;
        int ans = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (diff >= Math.abs(nums[i])) {
                diff = Math.abs(nums[i]);
                ans = nums[i];
            }
        }
        return ans;
    }
}
