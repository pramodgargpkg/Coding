package Leetcode.Interview;

import java.util.HashMap;
import java.util.Map;

public class DaysOfTheWeek {
    public String solution(String S, int K) {
        Map<String, Integer> mapToDay = new HashMap<>();
        mapToDay.put("Mon", 0);
        mapToDay.put("Tue", 1);
        mapToDay.put("Wed", 2);
        mapToDay.put("Thu", 3);
        mapToDay.put("Fri", 4);
        mapToDay.put("Sat", 5);
        mapToDay.put("Sun", 6);

        int value = K % 7;
        int currDay = mapToDay.get(S);
        int ansDay = (currDay + value) % 7;
        for (Map.Entry<String, Integer> day : mapToDay.entrySet()) {
            if (day.getValue() == ansDay) {
                return day.getKey();
            }
        }

        return S;
    }
}
