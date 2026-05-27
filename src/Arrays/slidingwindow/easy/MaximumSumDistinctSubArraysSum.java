package Arrays.slidingwindow.easy;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MaximumSumDistinctSubArraysSum {

    public static int maxSumOfDistinctSubarraySum(int[] array, int k) {
        //lC: 2461
        //  Example 1:
        //  Input: nums = [1,5,4,2,9,9,9], k = 3
        //  Output: 15

        Map<Integer, Integer> map = new HashMap<>();
        int n = array.length;
        int sum = 0;
        int maxSum = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            sum += array[right];
            map.put(array[right],
                    map.getOrDefault(array[right], 0) + 1);

            if (right - left + 1 > k) {
                sum -= array[left];

                map.put(array[left], map.get(array[left]) - 1);

                if (map.get(array[left]) == 0) { map.remove(array[left]); }
                left++;
            }

            if (right - left + 1 == k && map.size() == k) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int maxCount = MaximumSumDistinctSubArraysSum.maxSumOfDistinctSubarraySum(new int[]{1, 5, 4, 2, 9, 9, 9}, 3);
        System.out.println(maxCount);
    }
}
