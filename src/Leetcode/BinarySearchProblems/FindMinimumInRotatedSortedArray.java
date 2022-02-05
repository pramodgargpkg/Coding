//problem - https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
//submission - https://leetcode.com/submissions/detail/634923705/
package Leetcode.BinarySearchProblems;

public class FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        int n = nums.length;
        int pivot = findPivot(nums, 0, n - 1);
        if (pivot == -1) {
            return nums[0];
        }

        if (pivot == nums.length - 1) {
            return nums[0];
        }
        return nums[pivot + 1];
    }

    private int findPivot(int[] arr, int low, int high) {
        if (high < low)
            return -1;
        if (high == low)
            return low;

        /* low + (high - low)/2; */
        int mid = (low + high) / 2;
        if (mid < high && arr[mid] > arr[mid + 1])
            return mid;
        if (mid > low && arr[mid] < arr[mid - 1])
            return (mid - 1);
        if (arr[low] >= arr[mid])
            return findPivot(arr, low, mid - 1);
        return findPivot(arr, mid + 1, high);
    }
}
