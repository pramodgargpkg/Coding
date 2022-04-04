package Leetcode.Interview.Amazon;

import java.util.ArrayList;
import java.util.List;

public class Example2 {
    public static List<Integer> numberOfItems(String s, List<Integer> startIndices, List<Integer> endIndices) {
        // Write your code here
        int[] prefix = new int[s.length()];
        int i = 0, j = 0;
        while (i < s.length() && s.charAt(i) != '|') {
            prefix[i] = 0;
            i++;
        }
        int count = 0;
        prefix[i]=0;
        i++;
        while (i<s.length()){
            if (s.charAt(i)=='|'){
                prefix[i] = prefix[i-1]+count;
                count=0;
            } else {
                prefix[i] = prefix[i-1];
                count++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int k = 0; k < startIndices.size(); k++) {
            ans.add(prefix[endIndices.get(k)-1]-prefix[startIndices.get(k)-1]);
        }
        return ans;
    }
}
