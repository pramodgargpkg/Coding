//problem - https://leetcode.com/problems/peak-index-in-a-mountain-array/
//O(n) Submission - https://leetcode.com/submissions/detail/478416670/
package leetcode;

public class PeakIndexInMountainArray {
    public int solution(int arr[]){
        for (int i=1;i<arr.length;i++){
            if (arr[i]>arr[i-1] && arr[i]>arr[i+1])
                return i;
        }
        return -1;
    }

    //binary search to be implemented
}
