//problem - https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/
//submission -https://leetcode.com/submissions/detail/674902416/
package Leetcode.BitManipulationProblems;

public class CountTripletsThatCanFormTwoArraysOfEqualXOR {
    public int countTriplets(int[] arr) {
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            int xor = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                xor = xor ^ arr[j];
                if (xor == 0) {
                    ans += j - i;
                }
            }
        }

        return ans;
    }
}
