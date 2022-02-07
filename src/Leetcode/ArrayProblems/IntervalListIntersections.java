//problem - https://leetcode.com/problems/interval-list-intersections/
//submission - https://leetcode.com/submissions/detail/636497952/
//submission2 - https://leetcode.com/submissions/detail/636501010/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntervalListIntersections {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<ArrayList<Integer>> intersectedIntervals = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {

            if ((firstList[i][0] >= secondList[j][0] && firstList[i][0] <= secondList[j][1])
                    || (firstList[i][0] <= secondList[j][0] && firstList[i][1] >= secondList[j][0])) {
                int start = Math.max(firstList[i][0], secondList[j][0]);
                int end = Math.min(firstList[i][1], secondList[j][1]);
                intersectedIntervals.add(new ArrayList<>(Arrays.asList(start, end)));
            }
            if (firstList[i][1] > secondList[j][1]) {
                j++;
            } else if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                i++;
                j++;
            }
        }

        int ans[][] = new int[intersectedIntervals.size()][2];
        for (int k = 0; k < intersectedIntervals.size(); k++) {
            ans[k][0] = intersectedIntervals.get(k).get(0);
            ans[k][1] = intersectedIntervals.get(k).get(1);
        }
        return ans;
    }

    public int[][] intervalIntersection2(int[][] firstList, int[][] secondList) {
        List<int[]> intersectedIntervals = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);
            if (start <= end)
                intersectedIntervals.add(new int[]{start, end});
            if (firstList[i][1] > secondList[j][1]) {
                j++;
            } else {
                i++;
            }
        }

        return intersectedIntervals.toArray(new int[intersectedIntervals.size()][]);
    }

}

