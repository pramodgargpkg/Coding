//problem - https://leetcode.com/problems/max-points-on-a-line/
//submission - https://leetcode.com/submissions/detail/648124896/
package Leetcode.HashMapProblems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MaxPointsOnALine {
    public int maxPoints(int[][] points) {
        Map<String, Set<Integer>> map = new HashMap<>();
        int ans = 0;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int x1 = points[i][0];
                int y1 = points[i][1];
                int x2 = points[j][0];
                int y2 = points[j][1];
                String s = "";
                if (x1 == x2) {
                    s = x1 + "+" + y1;
                } else {
                    double slope = (double) (y2 - y1) / (double) (x2 - x1);
                    double c = (double) y1 - (double) slope * x1;
                    s = slope + "+" + c;
                }
                if (!map.containsKey(s)){
                    map.put(s,new HashSet<>());
                }
                map.get(s).add(i);
                map.get(s).add(j);
                ans = Math.max(ans, map.get(s).size());
            }
        }
        return ans;

    }
}
