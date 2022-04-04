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
        while (j < s.length() && i < s.length()) {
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

    //submission2 - https://leetcode.com/submissions/detail/635027598/
    public List<Integer> partitionLabels2(String s) {
        Map<Character, Integer> charLastPosition = new HashMap<>();
        ArrayList<Integer> lengthOfPartitions = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            charLastPosition.put(s.charAt(i), i);
        }
        int end = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, charLastPosition.get(s.charAt(i)));
            if (end == i) {
                lengthOfPartitions.add(end - start + 1);
                start = i + 1;
                end = i + 1;
            }
        }
        return lengthOfPartitions;
    }

    //submisson3 - https://leetcode.com/submissions/detail/635030634/
    public List<Integer> partitionLabels3(String s) {
        int[] charLastPosition = new int[26];
        ArrayList<Integer> lengthOfPartitions = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            charLastPosition[s.charAt(i) - 'a'] = i;
        }
        int end = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, charLastPosition[s.charAt(i) - 'a']);
            if (end == i) {
                lengthOfPartitions.add(end - start + 1);
                start = i + 1;
                end = i + 1;
            }
        }
        return lengthOfPartitions;

    }
}
