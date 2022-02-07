//problem - https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/
//submission - https://leetcode.com/submissions/detail/636650618/
package Leetcode.ArrayProblems;

public class CheckIfAllTheIntegersInARangeAreCovered {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int count = 0;
        for (int i =left;i<=right;i++){
            for (int j=0;j<ranges.length;j++){
                if (i<=ranges[j][1] && i>=ranges[j][0]){
                    count++;
                    break;
                }
            }
        }
        return count==(right-left+1);
    }
}
