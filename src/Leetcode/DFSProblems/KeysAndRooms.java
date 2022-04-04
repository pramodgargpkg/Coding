//problem - https://leetcode.com/problems/keys-and-rooms/
//submission - https://leetcode.com/submissions/detail/648648975/
package Leetcode.DFSProblems;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KeysAndRooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        Queue<Integer> keys = new LinkedList<>();
        boolean[] visited = new boolean[n];
        keys.addAll(rooms.get(0));
        visited[0] = true;
        while (!keys.isEmpty()){
            int room = keys.poll();
            if (!visited[room]){
                keys.addAll(rooms.get(room));
            }
            visited[room]=true;
        }

        for (int i=0;i<n;i++){
            if (!visited[i]){
                return false;
            }
        }
        return true;
    }
}
