//problem - https://leetcode.com/problems/relative-sort-array/
//submission - https://leetcode.com/submissions/detail/631745448/
package Leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RelativeSortArray {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> noNotInArr2 = new HashMap<>();
        for (int num : arr2) {
            count.put(num, 0);
        }

        for (int num : arr1) {
            if (count.containsKey(num)) {
                count.put(num, count.get(num) + 1);
            } else {
                noNotInArr2.put(num, noNotInArr2.getOrDefault(num, 0) + 1);
            }
        }
        int j = 0;
        for (int num : arr2) {
            for (int i = 0; i < count.get(num); i++) {
                arr1[j] = num;
                j++;
            }
        }

        ArrayList<Integer> sortedNums = new ArrayList<>(noNotInArr2.keySet());
        Collections.sort(sortedNums);
        for (int num : sortedNums) {
            for (int i = 0; i < noNotInArr2.get(num); i++) {
                arr1[j] = num;
                j++;
            }
        }
        return arr1;
    }
}
