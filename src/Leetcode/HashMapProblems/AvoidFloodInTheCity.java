//problem - https://leetcode.com/problems/avoid-flood-in-the-city/
package Leetcode.HashMapProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class AvoidFloodInTheCity {
    public int[] avoidFlood(int[] rains) {
        Map<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < rains.length; i++) {
            if (rains[i] != 0)
                map.put(rains[i], false);
        }

        int[] ans = new int[rains.length];
        Arrays.fill(ans, -1);
        int i = 0, j = 0;
        while (i < rains.length) {
            if (rains[i] != 0) {
                if (!map.get(rains[i])) {
                    return new int[0];
                } else {
                    map.put(rains[i], true);
                    ans[i] = -1;
                    i++;
                }
            } else {
                j = i;
                while (rains[i] == 0) {
                    i++;
                }
            }

        }
        return ans;

    }
}
