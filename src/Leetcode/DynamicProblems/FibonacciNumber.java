//problem - https://leetcode.com/problems/fibonacci-number/
//submission - https://leetcode.com/submissions/detail/636576490/
package Leetcode.DynamicProblems;

public class FibonacciNumber {
    public int fib(int n) {
        int f_2=0,f_1=1;
        if (n==0){
            return f_2;
        }
        if (n==1){
            return f_1;
        }
        int curr = f_1;
        for (int i=2;i<=n;i++){
            curr = f_1+f_2;
            f_2 = f_1;
            f_1 = curr;
        }
        return curr;

    }
}
