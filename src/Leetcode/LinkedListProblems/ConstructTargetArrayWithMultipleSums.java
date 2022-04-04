package Leetcode.LinkedListProblems;

import java.util.Collections;
import java.util.PriorityQueue;

public class ConstructTargetArrayWithMultipleSums {
    public boolean isPossible(int[] target) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int num : target) {
            q.add(num);
            sum += num;
        }
        int count=1;
        while (!q.isEmpty()) {
            int temp = q.poll();
            sum -= temp;
            if (sum + count !=  temp) {
                return false;
            }
            count++;
        }
        return q.isEmpty();
    }
}
