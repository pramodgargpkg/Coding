//problem - https://leetcode.com/problems/jump-game-iv/
//submission - https://leetcode.com/submissions/detail/673822759/

package Leetcode.DFSProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class JumpGameIV {
    public int minJumps(int[] arr) {

        //create graph
        Map<Integer, List<Integer>> valueToIndex = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!valueToIndex.containsKey(arr[i])) {
                valueToIndex.put(arr[i], new ArrayList<>());
            }
            valueToIndex.get(arr[i]).add(i);
        }
        boolean[] visited = new boolean[arr.length];
        int[] minDistance = new int[arr.length];
        minDistance[0] = 0;
        visited[0] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.addAll(valueToIndex.get(arr[0]));
        int d = 0;
        while (!q.isEmpty()) {
            d++;
            int s = q.size();
            for (int i = 0; i < s; i++) {
                int temp = q.poll();
                if (temp < 0 || temp >= arr.length) {
                    continue;
                }
                if (!visited[temp]) {
                    visited[temp] = true;
                    minDistance[temp] = d;
                    q.add(temp + 1);
                    q.add(temp - 1);
                }
                if (valueToIndex.containsKey(arr[temp])) {
                    q.addAll(valueToIndex.get(arr[temp]));
                    valueToIndex.remove(arr[temp]);
                }

            }

            if (visited[arr.length - 1]) {
                return minDistance[arr.length - 1];
            }
        }
        return -1;


    }
}
