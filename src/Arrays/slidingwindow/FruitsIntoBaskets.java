package Arrays.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class FruitsIntoBaskets {
    public static int totalFruits(int[] fruits) {
        // max fruits we need to pick
        // LC 904
        // You are visiting a farm that has a single row of fruit trees arranged from left to right.
        // The trees are represented by an integer array fruits where fruits[i] is the type of fruit the ith tree produces.
        // You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:
        // You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on the amount of fruit each basket can hold.
        // Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
        // Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
        // Given the integer array fruits, return the maximum number of fruits you can pick.

        //Input: fruits = [1,2,1]
        //Output: 3
        //Explanation: We can pick from all 3 trees.

//        Input: fruits = [0,1,2,2]
//        Output: 3
//        Explanation: We can pick from trees [1,2,2].
//        If we had started at the first tree, we would only pick from trees [0,1].
//        Example 3:
//
//        Input: fruits = [1,2,3,2,2]
//        Output: 4
//        Explanation: We can pick from trees [2,3,2,2].
//        If we had started at the first tree, we would only pick from trees [1,2].

        int left = 0;
        int totalFruits = 0;
        Map<Integer, Integer> bucket = new HashMap<>();

        for (int right = 0; right < fruits.length; right++) {
            bucket.put(fruits[right], bucket.getOrDefault(fruits[right], 0) + 1);
            while (bucket.size() > 2) {
                bucket.put(fruits[left], bucket.get(fruits[left]) - 1);
                if (bucket.get(fruits[left]) == 0) {
                    bucket.remove(fruits[left]);
                }
                left++;
            }
            totalFruits = Math.max(totalFruits, right - left + 1);
        }
        return totalFruits;
    }

    public static void main(String[] args) {
        int fruits = FruitsIntoBaskets.totalFruits(new int[]{1, 2, 3, 2, 2});
        System.out.println(fruits);
    }
}
