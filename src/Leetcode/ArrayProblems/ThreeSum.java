//problem - https://leetcode.com/problems/3sum/
//submission1 TLE - https://leetcode.com/submissions/detail/635137829/
//submission2-https://leetcode.com/submissions/detail/635154822/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriple = new HashSet<>();
        HashMap<Integer, ArrayList<Integer>> numsMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!numsMap.containsKey(nums[i])) {
                numsMap.put(nums[i], new ArrayList<>(Arrays.asList(i)));
            } else {
                numsMap.get(nums[i]).add(i);
            }
        }

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                int temp = nums[i] + nums[j];
                if (numsMap.containsKey(-temp)) {
                    ArrayList<Integer> tempA = numsMap.get(-temp);
                    for (int k : tempA) {
                        if (k != i && k != j) {
                            ArrayList<Integer> tempTriplet = new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k]));
                            Collections.sort(tempTriplet);
                            if (!uniqueTriple.contains(tempTriplet)) {
                                uniqueTriple.add(tempTriplet);
                            }
                        }
                    }
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<List<Integer>>(uniqueTriple);
        return ans;
    }

    public List<List<Integer>> threeSum2(int[] nums) {
        Set<List<Integer>> uniqueTriple = new HashSet<>();
        Arrays.sort(nums);
        for (int i=0;i<nums.length-2;i++){
            int j = i+1,k=nums.length-1;
            while (j<k){
                if (nums[j]+nums[k]>-nums[i]){
                    k--;
                } else if (nums[j]+nums[k]<-nums[i]){
                    j++;
                } else {
                    uniqueTriple.add(new ArrayList<>(Arrays.asList(nums[i],nums[j],nums[k])));
                    j++;
                }
            }
        }


        List<List<Integer>> ans = new ArrayList<List<Integer>>(uniqueTriple);
        return ans;
    }
}
