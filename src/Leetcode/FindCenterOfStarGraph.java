//problem - https://leetcode.com/problems/find-center-of-star-graph/
//submision - https://leetcode.com/submissions/detail/611428846/
package Leetcode;

import java.util.HashSet;

public class FindCenterOfStarGraph {
    public int findCenter(int[][] edges) {
        HashSet<Integer> nodes = new HashSet<>();
        nodes.add(edges[0][0]);
        nodes.add(edges[0][1]);
        for (int i = 1; i < edges.length; i++) {
            if (nodes.contains(edges[i][0])) {
                return edges[i][0];
            } else return edges[i][1];
        }
        return -1;
    }

    //submission - https://leetcode.com/submissions/detail/611429905/
    public int findCenter2(int[][] edges) {
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        } else {
            return edges[0][1];
        }
    }

    //submission - https://leetcode.com/submissions/detail/611430462/
    public int findCenter3(int[][] edges) {
        return edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1] ? edges[0][0] : edges[0][1];
    }
}
