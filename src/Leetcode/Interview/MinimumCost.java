package Leetcode.Interview;

//   cost_f = 0
//           i = 1
//           ind = 0
//
//           for i in range(1, len(s)):
//           cur, c_cost = s[i], cost[i]
//           prev, p_cost = s[i-1], cost[i-1]
//           if ind == 1:
//           prev, p_cost = prev_i, cost_i
//
//           if cur == prev:
//           if c_cost >= p_cost:
//           cost_f += p_cost
//           prev_i, cost_i = 0,0
//           ind = 0
//
//           if c_cost < p_cost:
//        cost_f += c_cost
//        ind = 1
//        prev_i, cost_i = prev, p_cost
//
//        else:
//        prev_i, cost_i = 0,0
//        ind = 0
//        return cost_f
public class MinimumCost {
    public int solution(String S, int[] C) {
        int totalCost = 0;
        char prev = S.charAt(0);
        int maxCost = C[0];
        int curTotalCost = C[0];
        int length = S.length();
        for (int i = 1; i < length; i++) {
            char c = S.charAt(i);
            int curCost = C[i];
            if (c == prev) {
                maxCost = Math.max(maxCost, curCost);
                curTotalCost += curCost;
            } else {
                totalCost += curTotalCost - maxCost;
                prev = c;
                maxCost = curCost;
                curTotalCost = curCost;
            }
        }
        totalCost += curTotalCost - maxCost;
        return totalCost;

    }
}
