//problem - https://leetcode.com/problems/search-a-2d-matrix/
//submission - https://leetcode.com/submissions/detail/634335711/
package Leetcode.BinarySearchProblems;

public class SearchIn2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length, columns = matrix[0].length;
        if (target < matrix[0][0] || target > matrix[rows - 1][columns - 1]) {
            return false;
        }
        int row = searchRow(matrix, target);
        if (row == -1) {
            return false;
        }
        return binarySearchOnRow(matrix[row], target);
    }

    private boolean binarySearchOnRow(int[] matrix, int target) {
        int left = 0, right = matrix.length;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (target == matrix[mid]) {
                return true;
            } else if (target > matrix[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }

    private int searchRow(int[][] matrix, int target) {
        int top = 0, bottom = matrix.length, columns = matrix[0].length;
        while (top <= bottom) {
            int mid = top + (bottom - top) / 2;
            if (target >= matrix[mid][0] && target <= matrix[mid][columns - 1]) {
                return mid;
            } else if (target > matrix[mid][columns - 1]) {
                top = mid + 1;
            } else {
                bottom = mid - 1;
            }
        }
        return -1;
    }
}
