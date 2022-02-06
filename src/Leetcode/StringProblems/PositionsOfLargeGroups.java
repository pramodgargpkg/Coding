//problem - https://leetcode.com/problems/positions-of-large-groups/
//submission - https://leetcode.com/submissions/detail/635222478/
package Leetcode.StringProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PositionsOfLargeGroups {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ans = new ArrayList<>();
        int j = 0;
        while (j < s.length()) {
            int i = j, start = j;
            int count = 0;
            char ch = s.charAt(i);
            while (i < s.length() && ch == s.charAt(i)) {
                i++;
                count++;
            }
            if (count >= 3) {
                ans.add(new ArrayList<>(Arrays.asList(start, i-1)));
            }
            j = i++;
        }
        return ans;
    }
}
