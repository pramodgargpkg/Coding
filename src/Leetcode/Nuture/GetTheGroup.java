package Leetcode.Nuture;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GetTheGroup {
    static class UnionFind {
        Map<Integer, Integer> parents;
        Map<Integer, Integer> sizes;

        public UnionFind(int n) {
            parents = new HashMap<>();
            sizes = new HashMap<>();
            for (int i = 1; i <= n; i++) {
                parents.put(i, i);
                sizes.put(i, 1);
            }
        }

        public int totalSize(int v1, int v2) {
            int p1 = find(v1), p2 = find(v2);
            int s1 = sizes.get(p1), s2 = sizes.get(p2);
            if (p1 == p2) {
                return s1;
            }
            return s1 + s2;
        }

        public void union(int v1, int v2) {
            int p1 = find(v1), p2 = find(v2);

            int s1 = sizes.get(p1), s2 = sizes.get(p2);
            if (p1 == p2) return;
            if (s1 < s2) {
                parents.put(p1, p2);
                sizes.put(p2, s1 + s2);
            } else {
                parents.put(p2, p1);
                sizes.put(p1, s1 + s2);
            }

        }

        public int find(int v) {
            while (parents.get(v) != v) {
                parents.put(v, parents.get(parents.get(v)));
                v = parents.get(v);
            }
            return v;
        }
    }

    public static List<Integer> getTheGroups(int n, List<String> queryType, List<Integer> students1, List<Integer> students2) {
        UnionFind uf = new UnionFind(n);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < queryType.size(); i++) {
            String query = queryType.get(i);
            int friend1 = students1.get(i);
            int friend2 = students2.get(i);
            if (query.equals("Friend")) {
                uf.union(friend1, friend2);
            } else {
                ans.add(uf.totalSize(friend1, friend2));
            }
        }
        return ans;
    }
}
