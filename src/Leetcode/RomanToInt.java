//problem - https://leetcode.com/problems/roman-to-integer/
//submission - https://leetcode.com/submissions/detail/634359646/
package Leetcode;

import java.util.HashMap;
import java.util.Map;

public class RomanToInt {
    public int romanToInt(String s) {
        Map<String, Integer> romanMap = new HashMap<>();
        romanMap.put("I", 1);
        romanMap.put("V", 5);
        romanMap.put("X", 10);
        romanMap.put("L", 50);
        romanMap.put("C", 100);
        romanMap.put("D", 500);
        romanMap.put("M", 1000);
        romanMap.put("IV", 4);
        romanMap.put("IX", 9);
        romanMap.put("XL", 40);
        romanMap.put("XC", 90);
        romanMap.put("CD", 400);
        romanMap.put("CM", 900);
        int num = 0;
        int i = 0;
        while (i < s.length()) {
            if (i + 1 < s.length() && romanMap.containsKey(s.substring(i, i + 2))) {
                num += romanMap.get(s.substring(i, i + 2));
                i += 2;
           } else {
                num += romanMap.get(s.substring(i, i + 1));
                i++;
            }
        }
        return num;
    }
}
