package Leetcode.ArrayProblems;

public class SplitArrayIntoConsecutiveSubsequences {
    public boolean isPossible(int[] nums) {
        int freq = 0;
        int i = 0;
        while (i < nums.length) {
            int temp = 1;
            int j = i + 1;
            while (j < nums.length && nums[i] == nums[j]) {
                temp++;
                j++;
            }
            i = j;
            freq = Math.max(temp, freq);
        }

        return freq * 3 <= nums.length;
    }
}
