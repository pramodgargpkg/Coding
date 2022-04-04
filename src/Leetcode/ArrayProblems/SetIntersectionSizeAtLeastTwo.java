//problem - https://leetcode.com/problems/set-intersection-size-at-least-two/
//submission - https://leetcode.com/submissions/detail/648740390/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetIntersectionSizeAtLeastTwo {
    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(o -> o[1]));
        Set<Integer> ans = new HashSet<>();
        ans.add(intervals[0][1]);
        ans.add(intervals[0][1] - 1);
        for (int[] interval : intervals) {
            List<Integer> existingNums = new ArrayList<>();
            for (int num : ans) {
                if (num >= interval[0] && num <= interval[1]) {
                    existingNums.add(num);
                    if (existingNums.size() >= 2) {
                        break;
                    }
                }
            }
            int n = existingNums.size();
            int temp = interval[1];
            while (n < 2) {
                if(!ans.contains(temp)) {
                    ans.add(temp);
                    n++;
                }
                temp--;
            }
        }
        return ans.size();
    }
}
