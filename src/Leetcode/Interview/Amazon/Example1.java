package Leetcode.Interview.Amazon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Example1 {
    public static List<Integer> minimalHeaviestSetA(List<Integer> arr) {
        // Write your code here
        List<Integer> ans = new ArrayList<>();
        List<Integer> ans2 = new ArrayList<>();
        Collections.sort(arr);
        int i = 0, j = arr.size() - 1;
        int sum1 = 0, sum2 = 0;
        int lastElement = -1;
        while (i < j) {
            if (sum2 < sum1 || lastElement == arr.get(j)) {
                sum2 += arr.get(j);
                lastElement = arr.get(j);
                ans.add(0, arr.get(j));
                j--;
            } else {
                sum1 += arr.get(i);
                lastElement = arr.get(i);
                ans.add(arr.get(i));
                i++;
            }
        }
        System.out.println(ans.retainAll(ans2));
        return ans;

    }
}
