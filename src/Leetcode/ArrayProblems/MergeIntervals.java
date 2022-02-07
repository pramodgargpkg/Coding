//problem - https://leetcode.com/problems/merge-intervals/
//submission - https://leetcode.com/submissions/detail/636369643/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (interval1, interval2) -> interval1[0] - interval2[0] != 0 ? interval1[0] - interval2[0] : interval1[1] - interval2[1]);

        List<List<Integer>> mergedIntervals = new ArrayList<>();
        int i = 0;
        while (i < intervals.length) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            while (i < intervals.length && intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
                i++;
            }
            mergedIntervals.add(new ArrayList<>(Arrays.asList(start, end)));
        }
        int ans[][] = new int[mergedIntervals.size()][2];
        for (int j = 0; j < mergedIntervals.size(); j++) {
            ans[j][0] = mergedIntervals.get(j).get(0);
            ans[j][1] = mergedIntervals.get(j).get(1);
        }
        return ans;
    }
}
