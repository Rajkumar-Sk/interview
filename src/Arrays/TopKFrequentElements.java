package Arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
//Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.
//Example 1:
//Input: nums = [1,1,1,2,2,3], k = 2
//Output: [1,2]
//Example 2:
//Input: nums = [1], k = 1
//Output: [1]
//Example 3:
//Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
//Output: [1,2]

public class TopKFrequentElements {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));
        for(int key: map.keySet()){
            pq.add(key);
            if(pq.size()>k)
                pq.poll();
        }
        int[] res = new int[k];
        int i = 0;
        while(!pq.isEmpty()){
            res[i++]=pq.poll();
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(TopKFrequentElements.topKFrequent(new int[]{3,2,1,5,6,4}, 2));
    }
}
