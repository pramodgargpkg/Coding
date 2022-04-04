package Leetcode.DynamicProblems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Triangle {
    public int minimumTotal(List<List<Integer>> triangle) {
        List<Integer> dp = new ArrayList<>();
        dp.addAll(triangle.get(0));

        for (int i=1;i<triangle.size();i++){
            List<Integer> temp =  new ArrayList<>();
            List<Integer> curr = triangle.get(i-1);
            for (int j=0;j<triangle.get(i).size();j++){
                int t=Integer.MAX_VALUE;
                if (j-1>=0){
                    t = Math.min(t,dp.get(j-1));
                }

                t = Math.min(t,curr.get(j));
                temp.add(t+triangle.get(i).get(j));

            }
        }

        //ans
        return Collections.min(dp);
    }
}
