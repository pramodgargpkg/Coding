package Leetcode.GraphProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class ClassifyEdges {
    public static class Pair implements Comparable<Pair>{
        Integer first;
        Integer second;

        Pair(Integer r, Integer c) {
            this.first = r;
            this.second = c;
        }

        @Override
        public int hashCode() {
            return super.hashCode();
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "first=" + first +
                    ", second=" + second +
                    '}';
        }

        @Override
        public int compareTo(Pair o) {
            return 0;
        }
    }

    public static List<String> classifyEdges(int gNodes, List<Integer> gFrom, List<Integer> gTo, List<Integer> gWeight) {
        List<Pair> adj[] = new ArrayList[gNodes + 1];
        for(int i=0;i<=gNodes;i++){
            adj[i] = new ArrayList<>();
        }
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < gFrom.size(); i++) {
            ans.add("NO");
        }
        PriorityQueue<Pair> q = new PriorityQueue<>();
        List<Integer> dest = new ArrayList<>();
        for (int i = 0; i < gNodes + 1; i++) {
            dest.add(Integer.MAX_VALUE);
        }

        List<Integer> parent[] = new List[gNodes + 1];
        for(int i=0;i<=gNodes;i++){
            parent[i] = new ArrayList<>();
        }
        Map<Pair, Integer> mp = new HashMap<>();
        int i, u, v, w;
        for (i = 0; i < gFrom.size(); i++) {
            adj[gFrom.get(i)].add(new Pair(gTo.get(i), gWeight.get(i)));
            adj[gTo.get(i)].add(new Pair(gFrom.get(i), gWeight.get(i)));
            mp.put(new Pair(gFrom.get(i), gTo.get(i)), i);
            mp.put(new Pair(gTo.get(i), gFrom.get(i)), i);
        }
        q.add(new Pair(0, 1));
        dest.set(1, 0);
        while (!q.isEmpty()) {
            u = q.peek().second;
            q.poll();
            for (Pair edge : adj[u]) {
                v = edge.first;
                w = edge.second;
                if (dest.get(v) > dest.get(u) + w) {
                    parent[v].clear();
                }

                if (dest.get(v) >= dest.get(u) + w) {
                    dest.set(v, dest.get(u) + w);
                    parent[v].add(u);
                    q.add(new Pair(-dest.get(v), v));
                }
            }

        }

        trace_path(gNodes, parent, ans, mp);
        return ans;

    }

    private static void trace_path(int c, List<Integer>[] parent, List<String> ans, Map<Pair, Integer> mp) {
        for (int p : parent[c]) {
            Pair pair = new Pair(p,c);
            ans.set(mp.get(pair), "YES");
            trace_path(p, parent, ans, mp);
        }
    }
}
