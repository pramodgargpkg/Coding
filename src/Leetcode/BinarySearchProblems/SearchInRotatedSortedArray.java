package Leetcode.BinarySearchProblems;

public class SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivot = findPivot(nums, 0, n - 1);
        if (pivot == -1)
            return binarySearch(nums, 0, n - 1, target);

        if (nums[pivot] == target)
            return pivot;
        if (nums[0] <= target)
            return binarySearch(nums, 0, pivot - 1, target);
        return binarySearch(nums, pivot + 1, n - 1, target);
    }

    private int binarySearch(int[] arr, int low, int high, int target) {
        if (high < low)
        return -1;

        /* low + (high - low)/2; */
        int mid = (low + high) / 2;
        if (target == arr[mid])
            return mid;
        if (target > arr[mid])
            return binarySearch(arr, (mid + 1), high, target);
        return binarySearch(arr, low, (mid - 1), target);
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

