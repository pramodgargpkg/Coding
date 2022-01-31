//problem - https://leetcode.com/problems/frog-jump/
//submission - https://leetcode.com/submissions/detail/631561982/

package Leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FrogJump {
    public boolean canCross(int[] stones) {
        int length = stones.length;
        Map<Integer, Set<Integer>> canJump = new HashMap<>();
        for (int i = 0; i < length; i++) {
            canJump.put(stones[i], new HashSet<>());
        }
        canJump.get(0).add(1);
        for (int i = 0; i < length; i++) {
            for (int k : canJump.get(stones[i])) {
                if (i == 0) {
                    if (canJump.containsKey(1)) {
                        canJump.get(1).add(1);
                    }
                } else {
                    for (int j = k - 1; j <= k + 1; j++) {
                        if (j > 0 && canJump.containsKey(stones[i] + j)) {
                            canJump.get(stones[i] + j).add(j);
                        }
                    }
                }
            }
        }
        return canJump.get(stones[length - 1]).size() > 0;
    }
}
