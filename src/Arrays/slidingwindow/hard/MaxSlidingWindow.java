package Arrays.slidingwindow.hard;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MaxSlidingWindow {

    //You are given an array of integers nums, there is a sliding window of size k which is moving from the very
    // left of the array to the very right.
    // You can only see the k numbers in the window. Each time the sliding window moves right by one position.
    //Return the max sliding window.

    //Example 1:
    //Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
    //Output: [3,3,5,5,6,7]
    //Explanation:
    //Window position                Max
    //---------------               -----
    //[1  3  -1] -3  5  3  6  7       3
    // 1 [3  -1  -3] 5  3  6  7       3
    // 1  3 [-1  -3  5] 3  6  7       5
    // 1  3  -1 [-3  5  3] 6  7       5
    // 1  3  -1  -3 [5  3  6] 7       6
    // 1  3  -1  -3  5 [3  6  7]      7

    //Example 2:
    //Input: nums = [1], k = 1
    //Output: [1]

    public static int[] maxSlidingWindow(int[] array, int k) {
        //this will give O(n^2)
        int n = array.length;
        int[] maxArray = new int[n - k + 1];
        for (int left = 0; left < n - k + 1; left++) {
            int currMax = Integer.MIN_VALUE;
            int right = left;
            while (right < left + k) {
                currMax = Math.max(currMax, array[right]);
                right++;
            }
            maxArray[left] = currMax;
        }

        return maxArray;
    }

    public static int[] maxSlidingWindowOptimized(int[] array, int k) {
        //this will give linear time O(n)
        //Example 1:
        //Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
        //Output: [3,3,5,5,6,7]
        int n = array.length;
        //Step 1:
        //Here Deque stores only indices
        Deque<Integer> deque = new ArrayDeque<>();
        int[] maxArray = new int[n - k + 1];

        //Step 2: Set up the deque for the first 'k' elements
        for (int i = 0; i < k; i++) {
            // first check the queue contains smaller elements than current element,
            // if so remove them until next greater element than current element
            while (!deque.isEmpty() && array[deque.peekLast()] <= array[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }

        //Step 3
        //Store the first indices from the deque as it is maximum element in the first window
        maxArray[0] = array[deque.peekFirst()];

        //Step 4
        // move forward to the next window
        for (int i = k; i < n; i++) {
            // current window starts at <= i-k | < i-k+1
            //if current i is point to outside of the boundary we can remove as we come to new window
            if (deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // check the queue contains smaller elements than current element,
            // if so remove them until next greater element than current element
            while (!deque.isEmpty() && array[deque.peekLast()] <= array[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            maxArray[i - k + 1] = array[deque.peekFirst()];
        }

        return maxArray;
    }

    public static void main(String[] args) {
        int[] maxArray = MaxSlidingWindow.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        System.out.println(Arrays.toString(maxArray));

        int[] maxArrayOptimised = MaxSlidingWindow.maxSlidingWindowOptimized(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        System.out.println(Arrays.toString(maxArrayOptimised));
    }
}
