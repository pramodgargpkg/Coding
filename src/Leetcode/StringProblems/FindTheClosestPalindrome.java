// Failed
//problem - https://leetcode.com/problems/find-the-closest-palindrome/
//submission - https://leetcode.com/submissions/detail/635212962/
package Leetcode.StringProblems;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindTheClosestPalindrome {
    public String nearestPalindromic(String n) {
        int i = 0, j = n.length() - 1;
        if (n.charAt(0) == '1'){
           int k =1;
           boolean flag = false;
           while (k<n.length()){
               if (n.charAt(k)!='0'){
                   flag = true;
               }
               k++;
           }
           if (!flag){
               return String.valueOf(Integer.parseInt(n)-1);
           }
        }

        if (n.equals("11")){
            return "9";
        }
        int flag = 0;
        while (i < j) {
            if (n.charAt(i) != n.charAt(j)) {
                flag = 1;
                int temp1 = Integer.parseInt(n.charAt(i) + Character.toString(n.charAt(j)));
                int temp2 = Integer.parseInt(n.charAt(j) + Character.toString(n.charAt(j)));
                int temp3 = Integer.parseInt(n.charAt(i) + Character.toString(n.charAt(i)));
                if (Math.abs(temp1 - temp2) > Math.abs(temp1 - temp3)) {
                    n = n.substring(0, j) + n.charAt(i) + n.substring(j + 1);
                } else {
                    n = n.substring(0, i) + n.charAt(j) + n.substring(i + 1);
                }
            }
            if (i + 1 == j && flag == 0) {
                flag = 1;
                if (n.charAt(i) == '0') {
                    n = n.substring(0, i) + "11" + n.substring(j + 1);
                }else if (n.charAt(i) == '1') {
                    n = n.substring(0, i) + "00" + n.substring(j + 1);
                } else {
                    n = n.substring(0, i) + (Integer.parseInt(n.charAt(i) + Character.toString(n.charAt(i + 1))) - 11) + n.substring(j + 1);
                }
            }
            i++;
            j--;
        }
        if (flag == 0) {
            if (n.charAt(i) == '0') {
                n = n.substring(0, i) + "1" + n.substring(j + 1);
            } else {
                n = n.substring(0, i) + (Integer.parseInt(Character.toString(n.charAt(i))) - 1) + n.substring(j + 1);
            }
        }
        return n;
    }
}
