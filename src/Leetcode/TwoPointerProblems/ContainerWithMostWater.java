//problem - https://leetcode.com/problems/container-with-most-water/
//submission - TLE - https://leetcode.com/submissions/detail/636447491/
//submission2 - Accepted - https://leetcode.com/submissions/detail/636469234/
package Leetcode.TwoPointerProblems;

public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int length = height.length;
        int area = Integer.MIN_VALUE;
        for (int i = 1; i < length; i++) {
            int short_max_lenght = Integer.MIN_VALUE;
            for (int j = 0; j < i; j++) {
                if (short_max_lenght < height[j]) {
                    short_max_lenght = height[j];
                    area = Math.max(area, Math.min(height[i], height[j]) * (i - j));
                }
            }
        }
        return area;
    }

    public int maxArea2(int[] height) {
        int area = Integer.MIN_VALUE;
        int i = 0, j = height.length - 1;
        while (i < j) {
            area = Math.max(area, Math.min(height[i], height[j]) * (j - i));
            if (height[i] > height[j]) {
                j--;
            } else {
                i++;
            }
        }
        return area;
    }
}
