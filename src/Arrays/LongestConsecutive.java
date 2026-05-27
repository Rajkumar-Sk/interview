package Arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
    //longest consecutive exactly 1 greater
    public static int longestCons(int[] nums){
        Set<Integer> hashSet = new HashSet<>();
        for(int num : nums){
            hashSet.add(num);
        }
        int longest = 0;
        for(int num : nums) {
            if(hashSet.contains(num-1)) {
                //not the start of the sequence so continue
                continue;
            }
            int length = 1;
            while(hashSet.contains(num+length)) {
                length++;
            }
            longest = Math.max(longest, length);
        }

        return longest;
    }

    public static void main(String[] args) {
        System.out.println(LongestConsecutive.longestCons(new int[]{2,3,4,5, 10, 9}));
    }
}
