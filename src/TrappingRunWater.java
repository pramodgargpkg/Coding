import java.util.Stack;

//time - O(n)
//space - O(n)
public class TrappingRunWater {
    public int trap(int[] height) {
        //stack
        //2-> 1 ->  3-2-1 -2 > - 1 +2 unit of water  - 1 -4
        Stack<Integer> stack = new Stack<>();

        int ans = 0;
        int i = 0;
        while (i < height.length) {
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {

                int temp = stack.pop();
                if (stack.isEmpty()) {
                    break;
                }
                int d = i - stack.peek() - 1;
                int heightOfWater = Math.min(height[stack.peek()], height[i]) - height[temp];
                ans += d * heightOfWater;
            }

            stack.push(i);
            i++;
        }

        return ans;
    }
}
