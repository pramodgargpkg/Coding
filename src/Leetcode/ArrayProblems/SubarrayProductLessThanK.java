//problem - https://leetcode.com/problems/subarray-product-less-than-k/
//submission - https://leetcode.com/submissions/detail/637273812/
//submission2 - https://leetcode.com/submissions/detail/637279645/
package Leetcode.ArrayProblems;

public class SubarrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int j = i, prod = 1;
            while (j < nums.length && prod * nums[j] < k) {
                count++;
                prod = prod * nums[j];
                j++;
            }
        }
        return count;
    }

    public int numSubarrayProductLessThanK2(int[] nums, int k) {
        int count = 0;
        int prod = 1, j = -1;
        for (int i = 0; i < nums.length; i++) {
            prod = prod * nums[i];
            while (prod >= k && j < i) {
                j++;
                prod = prod / nums[j];
            }
            count += i - j;
        }
        return count;
    }
}
