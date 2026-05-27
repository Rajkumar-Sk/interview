package Arrays;

import java.util.*;

public class ThreeSum {
    public static List<List<Integer>> threeSum(List<Integer> nums, int x) {

        Collections.sort(nums);


        List<List<Integer>> triplets = new ArrayList<>();

        for(int i=0; i<nums.size()-2; i++) {

            if(i > 0 && nums.get(i) == nums.get(i-1)) continue;
            int left = i+1;
            int right = nums.size()-1;

            while (left < right) {

                int sum = nums.get(left)
                        + nums.get(right)
                        + nums.get(i);
                if (sum == x) {
                    triplets.add(Arrays.asList(nums.get(left), nums.get(right), nums.get(i)));

                    left++;
                    right--;

                    while(left < right && nums.get(left) == nums.get(left-1)) {
                            left++;
                    }

                    while(left < right && nums.get(right) == nums.get(right+1)) {
                        right--;
                    }
                } else if (sum < x) left++;

                else right--;
            }
        }

        return triplets;
    }

    public static void main(String[] args) {
        System.out.println(ThreeSum.threeSum(new ArrayList<>(
                List.of(-1,0,1,2,-1,-4)), 0
        ));
    }
}
