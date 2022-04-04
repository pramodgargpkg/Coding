//problem - https://leetcode.com/problems/increasing-triplet-subsequence/
//submission - https://leetcode.com/submissions/detail/638046583/
package Leetcode.DynamicProblems;

public class IncreasingTripletSubsequence {
    public boolean increasingTriplet(int[] nums) {
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        for (int item : nums) {
            if (item <= min1) {
                min1 = item;
            } else if (item <= min2) {
                min2 = item;
            } else {
                return true;
            }
        }
        return false;
    }

}
