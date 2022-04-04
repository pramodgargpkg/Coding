//problem - https://leetcode.com/problems/trapping-rain-water/
//submission - https://leetcode.com/submissions/detail/649895426/
//submisson2 - https://leetcode.com/submissions/detail/649897944/
package Leetcode.DynamicProblems;

import java.util.Stack;

public class TrappingRainWater {
    public int trap(int[] height) {
        Stack<Integer> stack = new Stack<>();
        int ans = 0;
        int i = 0;
        while (i < height.length) {
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                int temp = stack.pop();
                if (stack.isEmpty()) {
                    break;
                }
                int d = i - stack.peek() - 1;
                int heightOfWater = Math.min(height[stack.peek()], height[i]) - height[temp];
                ans += d * heightOfWater;
            }

            stack.push(i);
            i++;
        }
        return ans;
    }

    public int trap2(int[] height) {
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        leftMax[0] = height[0];
        rightMax[height.length - 1] = height[height.length - 1];
        for (int i = 1; i < height.length; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
            rightMax[height.length - i - 1] = Math.max(rightMax[height.length - i], height[height.length - i - 1]);
        }

        int ans = 0;
        for (int i = 0; i < height.length; i++) {
            ans += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return ans;
    }
}
