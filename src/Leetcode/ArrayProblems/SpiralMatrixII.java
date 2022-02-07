//problem - https://leetcode.com/problems/spiral-matrix-ii/
//submission - https://leetcode.com/submissions/detail/636351448/
package Leetcode.ArrayProblems;

public class SpiralMatrixII {
    public int[][] generateMatrix(int n) {
        int matrix[][] = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1;
        int i = 1, dir = 0;
        while (i <= n * n) {
            if (dir == 0) {
                //go left
                for (int j = left; j <= right; j++) {
                    matrix[top][j] = i;
                    i++;
                }
                dir = 1;
                top++;
            } else if (dir == 1) {
                //go bottom
                for (int j = top; j <= bottom; j++) {
                    matrix[j][right] = i;
                    i++;
                }
                dir = 2;
                right--;
            } else if (dir == 2) {
                //go left
                for (int j = right; j >= left; j--) {
                    matrix[bottom][j] = i;
                    i++;
                }
                dir = 3;
                bottom--;
            } else {
                //go up
                for (int j = bottom; j >= top; j--) {
                    matrix[j][left] = i;
                    i++;
                }
                dir = 0;
                left++;
            }
        }
        return matrix;
    }
}
