package Arrays.slidingwindow.easy;

public class MaxConsecutiveOnes {

    //Given a binary array nums, return the maximum number of consecutive 1's in the array.

    //Example 1:
    //
    //Input: nums = [1,1,0,1,1,1]
    //Output: 3
    //Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.
    //Example 2:
    //
    //Input: nums = [1,0,1,1,0,1]
    //Output: 2

    private static int getMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int max = 0;
        int left =0;
        int count = 0;

        for(int right = 0; right < n; right++) {
            if(nums[right] != 1) {
                left = right;
            }
            max = Math.max(max, right-left+1);
        }

        return max;
    }
}
