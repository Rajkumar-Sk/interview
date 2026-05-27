package Arrays.slidingwindow.medium;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {
    //Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.
    //A subarray is a contiguous non-empty sequence of elements within an array.
    //Example 1:
    //
    //Input: nums = [1,1,1], k = 2
    //Output: 2
    //Example 2:
    //
    //Input: nums = [1,2,3], k = 3
    //Output: 2
    public static int getMax(int[] nums, int k) {
        int n = nums.length;
        int prefix = 0;
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            if(map.containsKey(prefix-k)) {
                count++;
            }
            map.put(prefix, map.getOrDefault(prefix, 0)+1);
        }
        return count;
    }

    public static void main(String[] args) {
        SubarraySumEqualsK.getMax(new int[]{1, 2, 3}, 3);
    }
}
