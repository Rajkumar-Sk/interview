package Arrays.stack.monotonic.medium;

import java.util.Stack;

public class StockSpan {
    public static int[] getSpan(int[] nums) {
        int n = nums.length;
        int[] span = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < n; i++) {

            while(!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }

            if(stack.isEmpty()) {
                span[i] = i+1;
            } else {
                span[i] = i - stack.peek();
            }

            stack.push(i);
        }

        return span;
    }

    public static void main(String[] args) {
        int[] span = StockSpan.getSpan(new int[]{100, 80, 60, 70, 60, 75, 85});
        System.out.println(span);
    }
}
