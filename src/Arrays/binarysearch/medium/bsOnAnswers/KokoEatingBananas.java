package Arrays.binarysearch.medium.bsOnAnswers;

public class KokoEatingBananas {
    // Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. The guards have gone and will come back in h hours.
    // Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile.
    // If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.
    // Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
    //
    // Return the minimum integer k such that she can eat all the bananas within h hours.

    //Example 1:
    //
    //Input: piles = [3,6,7,11], h = 8
    //Output: 4
    //Example 2:
    //
    //Input: piles = [30,11,23,4,20], h = 5
    //Output: 30
    //Example 3:
    //
    //Input: piles = [30,11,23,4,20], h = 6
    //Output: 23

    public static int kokoEatingBananas(int[] bananaPiles, int h) {
        int left = 0;
        int right = 0;
        int ans = -1;
        for(int bananas : bananaPiles) {
           right = Math.max(right, bananas);
        };

        while (left <= right) {
            int mid = left + (right-left)/2;
            if(canEatAtK(bananaPiles, h, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    private static boolean canEatAtK(int[] bananaPiles, int h, int k) {
        int hours = 0;
        for(int bananas : bananaPiles) {
            hours += (bananas + k-1) / k;
        }
        return hours <= h;
    }

    public static void main(String[] args) {
        int k = KokoEatingBananas.kokoEatingBananas(new int[]{3,6,7,11}, 8);
    }

}
