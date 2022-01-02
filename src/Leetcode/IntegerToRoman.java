//problem - https://leetcode.com/problems/integer-to-roman/
//submission - https://leetcode.com/submissions/detail/611398449/
package Leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class IntegerToRoman {
    public String intToRoman(int num) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "I");
        map.put(5, "V");
        map.put(10, "X");
        map.put(50, "L");
        map.put(100, "C");
        map.put(500, "D");
        map.put(1000, "M");
        map.put(4, "IV");
        map.put(9, "IX");
        map.put(40, "XL");
        map.put(90, "XC");
        map.put(400, "CD");
        map.put(900, "CM");
        List<Integer> romans = Arrays.asList(1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000);
        StringBuilder roman = new StringBuilder();
        while (num > 0) {
            for (int i = romans.size()-1; i >= 0; i--) {
                if (num > romans.get(i)) {
                    roman.append(map.get(romans.get(i)));
                    num -= romans.get(i);
                    break;
                } else if (num == romans.get(i)) {
                    roman.append(map.get(romans.get(i)));
                    num -= romans.get(i);
                    break;
                }
            }
        }
        return roman.toString();
    }
}
