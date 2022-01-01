//problem - https://leetcode.com/problems/palindrome-number/

package Leetcode;

public class PalindromeNumber {
    //submission - https://leetcode.com/submissions/detail/610940650/
    public boolean isPalindrome(int x) {
        String s = String.valueOf(x);
        StringBuilder stringBuilder =  new StringBuilder();
        stringBuilder.append(s);
        stringBuilder.reverse();
        return s.equals(stringBuilder.toString());
    }

    public boolean isPalindrome2(int x){
        int reverseNum=0;

    }
}
