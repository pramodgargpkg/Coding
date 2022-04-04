package Leetcode.LinkedListProblems;

import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> maximumQ = new LinkedList<>();
        int ans[] = new int[nums.length - k + 1];
        maximumQ.add(0);
        for (int i = 1; i < k; i++) {
            while (!maximumQ.isEmpty() && nums[maximumQ.getLast()] < nums[i]) {
                maximumQ.pollLast();
            }
            maximumQ.addLast(i);
        }
        ans[0] = nums[maximumQ.getFirst()];
        int j = 1;
        for (int i = k; i < nums.length; i++) {
            while (!maximumQ.isEmpty() && (nums[maximumQ.getFirst()] < nums[i] || maximumQ.getFirst() < i - k + 1)) {
                maximumQ.pollFirst();
            }
            while (!maximumQ.isEmpty() && nums[maximumQ.getLast()] < nums[i]) {
                maximumQ.pollLast();
            }
            maximumQ.addLast(i);
            ans[j] = nums[maximumQ.getFirst()];
            j++;
        }
        return ans;
    }
}
