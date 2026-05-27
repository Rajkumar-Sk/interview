package Arrays.stack.monotonic.medium;

import java.util.Arrays;
import java.util.Stack;

public class DailyTemperatures {
    //Daily Temperatures
    //Medium
    //Topics
    //premium lock icon
    //Companies
    //Hint
    //Given an array of integers temperatures represents the daily temperatures,
    // return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature.
    // If there is no future day for which this is possible, keep answer[i] == 0 instead.

    //Example 1:
    //
    //Input: temperatures = [73,74,75,71,69,72,76,73]
    //Output: [1,1,4,2,1,1,0,0]
    //Example 2:
    //
    //Input: temperatures = [30,40,50,60]
    //Output: [1,1,1,0]
    //Example 3:
    //
    //Input: temperatures = [30,60,90]
    //Output: [1,1,0]

    public static int[] getNextWarmer(int[] temps) {
        int n = temps.length;
        int[] warmer = new int[n];
        Arrays.fill(warmer, 0);

        Stack<Integer> stack = new Stack<>();

        for(int i= temps.length-1; i >= 0; i--) {

            while(!stack.isEmpty() && temps[stack.peek()] <= temps[i]) {
                stack.pop();
            }

            if(!stack.isEmpty()) {
                warmer[i] = stack.peek()-i;
            }

            stack.push(i);
        }

        return warmer;
    }

    public static void main(String[] args) {
        int[] temps = new int[]{30,60,90};
        int[] nextWarmer = DailyTemperatures.getNextWarmer(temps);
        System.out.println(Arrays.toString(nextWarmer));
    }
}
