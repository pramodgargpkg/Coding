//problem - https://leetcode.com/problems/partition-labels/
//submission - https://leetcode.com/submissions/detail/635003844/
package Leetcode.StringProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PartitionLabels {
    public class Pair {
        int firstOccurance;
        int lastOccurance;

        Pair(int a, int b) {
            firstOccurance = a;
            lastOccurance = b;
        }
    }

    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();
        Map<Character, Pair> charOccurance = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (charOccurance.containsKey(s.charAt(i))) {
                Pair pair = charOccurance.get(s.charAt(i));
                pair.lastOccurance = i;
                charOccurance.replace(s.charAt(i), pair);
            } else {
                charOccurance.put(s.charAt(i), new Pair(i, i));
            }
        }

        int j = 0, i = 0;
        while (j < s.length() && i<s.length()) {
            j = charOccurance.get(s.charAt(i)).lastOccurance;
            int start = i;
            while (i < j) {
                //to update end of substring
                if (charOccurance.get(s.charAt(i)).lastOccurance > j) {
                    j = charOccurance.get(s.charAt(i)).lastOccurance;
                }
                i++;
            }
            if (i == j) {
                ans.add(j - start + 1);
            }
            i++;
        }

        return ans;

    }
}
