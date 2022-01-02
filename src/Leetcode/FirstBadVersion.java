//problem - https://leetcode.com/problems/first-bad-version/
//submission - https://leetcode.com/submissions/detail/611350956/
package Leetcode;

public class FirstBadVersion {
    public int firstBadVersion(int n) {
        int low = 1, high = n, mid;
        int badVersion = 1;
        while (low <= high) {
            mid = (low + high) >>> 1;
            if (isBadVersion(mid)) {
                badVersion = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return badVersion;
    }

    public boolean isBadVersion(int version) {
        return false;
    }
}
