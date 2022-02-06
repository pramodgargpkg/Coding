//problem - https://leetcode.com/problems/sort-colors/
//submission - https://leetcode.com/submissions/detail/635856684/
//submission2 - https://leetcode.com/submissions/detail/635859286/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SortColors {
    public void sortColors(int[] nums) {
//        Map<Integer, Integer> colors = new HashMap<>();
        int colors[] = new int[]{0, 0, 0};
        for (int num : nums) {
            colors[num]++;
        }

//        ArrayList<Integer> sortedKeys
//                = new ArrayList<>(colors.keySet());

//        Collections.sort(sortedKeys);
        int i = 0;
        for (int k = 0; k < 3; k++) {
            for (int j = 0; j < colors[k]; j++) {
                nums[i] = k;
                i++;
            }
        }
    }
}
