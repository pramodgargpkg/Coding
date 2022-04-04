//problem - https://leetcode.com/problems/best-sightseeing-pair/
//submission - https://leetcode.com/submissions/detail/646926209/
package Leetcode.DynamicProblems;

public class BestSightseeingPair {
    public int maxScoreSightseeingPair(int[] values) {
        int maxValue = values[0];
        int i = 0;
        int ans = 0;
        for (int j=1;j<values.length;j++){
            ans = Math.max(ans,maxValue+i+values[j]-j);
            if (maxValue+i<j+values[j]){
                maxValue = values[j];
                i = j;
            }
        }
        return ans;
    }
}
