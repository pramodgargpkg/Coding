//problem - https://leetcode.com/problems/bitwise-and-of-numbers-range/
package Leetcode.BitManipulationProblems;

public class BitwiseANDOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        int ans = left;
        for (int i = left + 1; i <= right && i >= 0; i++) {
            ans &= i;
            if (ans == 0) {
                return ans;
            }
        }
        return ans;
    }

    public int rangeBitwiseAnd2(int left, int right) {
        int shiftcount = 0;
        while (left != right && left > 0) {
            shiftcount++;
            left = left >> 1;
            right = right >> 1;
        }
        return left << shiftcount;
    }
}
