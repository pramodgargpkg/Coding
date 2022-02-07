//problem - https://leetcode.com/problems/pascals-triangle-ii/
//submission - https://leetcode.com/submissions/detail/636356932/
package Leetcode.ArrayProblems;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangleII {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> prev = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        curr.add(1);
        prev.addAll(curr);
        for (int i = 1; i <= rowIndex; i++) {
            curr.clear();
            curr.add(1);
            for (int j = 0; j < prev.size() - 1; j++) {
                curr.add(prev.get(j) + prev.get(j + 1));
            }
            curr.add(1);
            prev.clear();
            prev.addAll(curr);
        }
        return curr;
    }

}
