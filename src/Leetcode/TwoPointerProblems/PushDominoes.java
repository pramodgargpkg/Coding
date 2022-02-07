//problem - https://leetcode.com/problems/push-dominoes/
//submission - https://leetcode.com/submissions/detail/636644983/
package Leetcode.TwoPointerProblems;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PushDominoes {
    public String pushDominoes(String dominoes) {
        char ch[] = dominoes.toCharArray();
        boolean flag = false;
        int i = 0, j = 0;
        while (j < ch.length) {
            if (ch[j] == 'L') {
                if (flag) {
                    int k = j;
                    while (i < k) {
                        ch[i] = 'R';
                        ch[k] = 'L';
                        i++;
                        k--;
                    }
                    i = j + 1;
                    flag = false;
                } else {
                    while (i <= j) {
                        ch[i] = 'L';
                        i++;
                    }
                }
            } else if (ch[j] == 'R') {
                if (flag) {
                    while (i < j) {
                        ch[i] = 'R';
                        i++;
                    }
                } else {
                    i = j;
                    flag = true;
                }
            }
            j++;
        }

        if (flag) {
            while (i < ch.length) {
                ch[i] = 'R';
                i++;
            }
        }

        String str = Stream.of(ch)
                .map(arr -> new String(arr))
                .collect(Collectors.joining());
        return str;

    }
}
