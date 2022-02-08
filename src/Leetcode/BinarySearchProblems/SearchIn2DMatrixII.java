//problem - https://leetcode.com/problems/search-a-2d-matrix-ii/
//submission - https://leetcode.com/submissions/detail/637105889/
package Leetcode.BinarySearchProblems;

public class SearchIn2DMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0, col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            }
            if (matrix[row][col] < target) {
                row++;
            } else {
                col--;
            }
        }
        return false;
    }
}
