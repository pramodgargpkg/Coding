//problem - https://leetcode.com/problems/count-pairs-of-nodes/
//submission TLE - https://leetcode.com/submissions/detail/651367313/
package Leetcode.GraphProblems;

import java.util.HashMap;
import java.util.Map;

public class CountPairsOfNodes {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int[][] nodes = new int[n + 1][n + 1];
        for (int i = 0; i < edges.length; i++) {
            int node1 = edges[i][0];
            int node2 = edges[i][1];
            nodes[node1][node2] += 1;
            nodes[node2][node1] += 1;
            nodes[node1][0] += 1;
            nodes[node2][0] += 1;
        }

        Map<Integer, Integer> countOfEdges = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            for (int j = i + 1; j <= n; j++) {
                int totalEdgesForPair = nodes[i][0] + nodes[j][0] - nodes[i][j];
                countOfEdges.put(totalEdgesForPair, countOfEdges.getOrDefault(totalEdgesForPair, 0) + 1);
            }
        }

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int a = 0;
            for (int key : countOfEdges.keySet()) {
                if (key > queries[i]) {
                    a += countOfEdges.get(key);
                }
            }
            ans[i] = a;
        }

        return ans;

    }
}
