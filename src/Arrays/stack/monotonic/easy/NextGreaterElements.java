package Arrays.stack.monotonic.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NextGreaterElements {

    public static List<Integer> nextGreater(int[] nums) {
        int n = nums.length;
        List<Integer> nextGreaterList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            nextGreaterList.add(-1);
        }

        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                nextGreaterList.set(i, stack.peek());
            }
            stack.push(nums[i]);
        }

        return nextGreaterList;
    }

    public static List<Integer> nextSmaller(int[] nums) {
        int n = nums.length;
        List<Integer> nextSmaller = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            nextSmaller.add(-1);
        }

        for(int i = 0; i < n; i++){
            while(!stack.isEmpty() && stack.peek() >= nums[i]) {
                boolean v = stack.peek() >= nums[i];
                stack.pop();
            }
            if(!stack.isEmpty()) {
                nextSmaller.set(i, stack.peek());
            }
            stack.push(nums[i]);
        }

        return nextSmaller;
    }

    public static void main(String[] args) {
        List<Integer> nextGreater = NextGreaterElements.nextGreater(new int[]{1, 3, 2, 4});
        System.out.println(nextGreater);
        List<Integer> nextSmaller = NextGreaterElements.nextSmaller(new int[]{1, 3, 2, 4});
    }
}
