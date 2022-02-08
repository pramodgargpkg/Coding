//problem - https://leetcode.com/problems/climbing-stairs/
//submission - https://leetcode.com/submissions/detail/637121484/
package Leetcode.DynamicProblems;

public class ClimbingStairs {
    public int climbStairs(int n) {
        int minus_1 = 2;
        int minus_2 = 1;
        if (n==1){
            return minus_2;
        }
        if (n==2){
            return minus_1;
        }
        int curr=0;
        for (int i=3;i<=n;i++){
            curr = minus_1+minus_2;
            minus_2 = minus_1;
            minus_1 = curr;
        }
        return curr;
    }
}
