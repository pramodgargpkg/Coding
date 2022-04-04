//problem - https://leetcode.com/problems/video-stitching/
//submission - https://leetcode.com/submissions/detail/659778693/
package Leetcode.ArrayProblems;

import java.util.Arrays;

public class VideoStitching {
    public int videoStitching(int[][] intervals, int time) {
        Arrays.sort(intervals, (interval1, interval2) -> interval1[0] - interval2[0] != 0 ? interval1[0] - interval2[0] : interval1[1] - interval2[1]);
        int dp[] = new int[time + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 1;
        for (int i = 0; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            for (int j = start; j <= end; j++) {

                if (j > end) {
                    break;
                }
                if (dp[start] == Integer.MAX_VALUE) {
                    break;
                }

                dp[j] = Math.min(dp[j], dp[start] + 1);
            }
        }
        return dp[time] == Integer.MAX_VALUE ? -1 : dp[time];
    }
}
