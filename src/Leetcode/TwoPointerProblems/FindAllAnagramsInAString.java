//problem - https://leetcode.com/problems/find-all-anagrams-in-a-string/
//submission - https://leetcode.com/submissions/detail/637355444/
package Leetcode.TwoPointerProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindAllAnagramsInAString {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        if (p.length() > s.length()) {
            return ans;
        }
        Map<Character, Integer> pMap = new HashMap<>();
        Map<Character, Integer> anagramMap = new HashMap<>();

        for (int i = 0; i < p.length(); i++) {
            pMap.put(p.charAt(i), pMap.getOrDefault(p.charAt(i), 0) + 1);
        }

        for (int i = 0; i < p.length(); i++) {
            anagramMap.put(s.charAt(i), anagramMap.getOrDefault(s.charAt(i), 0) + 1);
        }

        int l = p.length();
        int i = p.length();
        while (i < s.length()) {
            if (compare(anagramMap, pMap)) {
                ans.add(i - l);
            }
            anagramMap.put(s.charAt(i), anagramMap.getOrDefault(s.charAt(i), 0) + 1);

            if (anagramMap.get(s.charAt(i - l)) == 1) {
                anagramMap.remove(s.charAt(i - l));
            } else {
                anagramMap.put(s.charAt(i - l), anagramMap.get(s.charAt(i - l)) - 1);
            }
            i++;
        }

        if (compare(anagramMap, pMap)) {
            ans.add(i - l);
        }
        return ans;
    }

    private boolean compare(Map<Character, Integer> anagramMap, Map<Character, Integer> pmap) {
        for (Character ch : pmap.keySet()) {
            if (!anagramMap.containsKey(ch) || (int) anagramMap.get(ch) != (int) pmap.get(ch)) {
                return false;
            }
        }
        return true;
    }
}
