package Arrays.binarysearch.medium;

import java.util.Arrays;

public class RotateArrayK {
    //Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
    //Example 1:
    //
    //Input: nums = [1,2,3,4,5,6,7], k = 3
    //Output: [5,6,7,1,2,3,4]
    //Explanation:
    //rotate 1 steps to the right: [7,1,2,3,4,5,6]
    //rotate 2 steps to the right: [6,7,1,2,3,4,5]
    //rotate 3 steps to the right: [5,6,7,1,2,3,4]

    public static int[] rotateArray(int[] nums, int k) {
        int n = nums.length;
        k = k%n;
        int[] temp = new int[n];

        for(int i = 0; i < n; i++) {
            int newIndex = (i+k) % n;
            temp[newIndex] = nums[i];
        }

        for(int i = 0; i < n; i++){
            nums[i] = temp[i];
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] rotatedArray = RotateArrayK.rotateArray(new int[]{1,2,3,4,5}, 8);
        String string = Arrays.toString(rotatedArray);
        System.out.println(string);
    }
}
