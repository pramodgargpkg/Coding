//Problem - https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
//submission - https://leetcode.com/submissions/detail/634265556/
package Leetcode;

public class FindFirstAndLastPositionOfElementInSortedArray {
    public int[] searchRange(int[] nums, int target) {
        int ans[] = new int[]{-1, -1};
        ans[0] = leftSearch(nums, target);
        ans[1] = rightSearch(nums, target);
        return ans;

    }

    private int rightSearch(int[] nums, int target) {
        int ans = -1;
        int left = 0, right = nums.length - 1;
        while (left <=right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                ans = mid;
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    private int leftSearch(int[] nums, int target) {
        int ans = -1;
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                ans = mid;
                right = mid - 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
