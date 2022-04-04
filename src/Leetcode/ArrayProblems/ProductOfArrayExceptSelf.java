//problem - https://leetcode.com/problems/product-of-array-except-self/
//submission - https://leetcode.com/submissions/detail/638051130/
package Leetcode.ArrayProblems;

public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int countZero = 0;
        int[] ans = new int[nums.length];
        int prod = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                countZero++;
                continue;
            }
            prod *= nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            if (countZero > 0) {
                if (countZero > 1 || nums[i] != 0) {
                    ans[i] = 0;
                } else {
                    ans[i] = prod;
                }
            } else {
                ans[i] = prod / nums[i];
            }
        }
        return ans;
    }
}
