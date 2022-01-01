//problem - https://leetcode.com/problems/day-of-the-year/
//submission - https://leetcode.com/submissions/detail/478539756/
package Leetcode;

import java.util.HashMap;
import java.util.Map;

public class DayOfTheYear {
    public int solution(String date) {
        String computeDate[] = date.split("-");
        int year = Integer.parseInt(computeDate[0]);
        int month = Integer.parseInt(computeDate[1]);
        int day = Integer.parseInt(computeDate[2]);
        Map<Integer,Integer> days = new HashMap<>();
        days.put(0,0);
        days.put(1,31);
        days.put(2,59);
        days.put(3,90);
        days.put(4,120);
        days.put(5,151);
        days.put(6,181);
        days.put(7,212);
        days.put(8,243);
        days.put(9,273);
        days.put(10,304);
        days.put(11,334);
        days.put(12,365);
        int ans = days.get(month-1)+day;
        if (year%4==0 && month>2){
            if (year%100==0){
                if (year%400==0){
                    ans+=1;
                }
            } else {
                ans+=1;
            }
        }
        return ans;
    }
}
