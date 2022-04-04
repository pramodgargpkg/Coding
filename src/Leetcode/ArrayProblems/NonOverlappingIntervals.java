//problem - https://leetcode.com/problems/non-overlapping-intervals/
//submission - https://leetcode.com/submissions/detail/637830325/
package Leetcode.ArrayProblems;

import java.util.Arrays;

public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count = 1;
        Arrays.sort(intervals, (interval1, interval2) -> {
            return interval1[1] - interval2[1];
        });
        int end = intervals[0][1];
        for (int i = 1; i < intervals.length ; i++) {
            if (intervals[i][0]>=end) {
                end = intervals[i][1];
                count++;
            }
        }
        return intervals.length - count;
    }
}
