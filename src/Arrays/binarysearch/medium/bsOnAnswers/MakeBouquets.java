package Arrays.binarysearch.medium.bsOnAnswers;

public class MakeBouquets {

    //You are given an integer array bloomDay, an integer m and an integer k.
    //You want to make m bouquets. To make a bouquet, you need to use k adjacent flowers from the garden.
    //The garden consists of n flowers, the ith flower will bloom in the bloomDay[i] and then can be used in exactly one bouquet.
    //Return the minimum number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.
    //Example 1:
    //
    //Input: bloomDay = [1,10,3,10,2], m = 3, k = 1
    //Output: 3
    //Explanation: Let us see what happened in the first three days. x means flower bloomed and _ means flower did not bloom in the garden.
    //We need 3 bouquets each should contain 1 flower.
    //After day 1: [x, _, _, _, _]   // we can only make one bouquet.
    //After day 2: [x, _, _, _, x]   // we can only make two bouquets.
    //After day 3: [x, _, x, _, x]   // we can make 3 bouquets. The answer is 3.
    //Example 2:
    //
    //Input: bloomDay = [1,10,3,10,2], m = 3, k = 2
    //Output: -1
    //Explanation: We need 3 bouquets each has 2 flowers, that means we need 6 flowers. We only have 5 flowers so it is impossible to get the needed bouquets and we return -1.
    public static int minNumberDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if (m * k > n) return -1;
        int left = 1;
        int right = 0;

        for (int bloom : bloomDay) right = Math.max(right, bloom);

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if(canMake(bloomDay, mid, m, k)) {
                right = mid;
            } else {
                left = mid+1;
            }

        }

        return right;
    }

    private static boolean canMake(int[] bloomDay, int day, int m, int k) {
        int bouquets = 0;
        int streak = 0;

        for (int bloom : bloomDay) {
            if (bloom <= day) {
                streak++;
                if (streak == k) {
                    bouquets++;
                    streak = 0;
                }
            } else {
                streak = 0;
            }
        }

        return bouquets >= m;
    }

    public static void main(String[] args) {
        int[] bloomDay = new int[]{1, 10, 3, 10, 2};
        int m = 3;
        int k = 1;
        int minNumberDays = MakeBouquets.minNumberDays(bloomDay, m, k);
        System.out.println(minNumberDays);
    }
}
