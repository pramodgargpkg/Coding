package Leetcode.Microsoft;

public class HorizontalBrush {
    public int solution(int[] buildings) {
        // write your code in Java SE 8
        long brushCount = 0;
        int prevHeight = 0;
        for (int i = 0; i < buildings.length; i++) {
            if (buildings[i] > prevHeight) {
                brushCount += buildings[i] - prevHeight;
            }

            prevHeight = buildings[i];
        }
        if (brushCount > 1e9) {
            return -1;
        }
        return (int) brushCount;
    }
}
