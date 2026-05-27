package Arrays.slidingwindow.medium;

import java.util.Arrays;

public class ProdOfArray {
    //product of array itself -
    // basically u need to product the prefix of an element(i)
    // and suffix of the element
    // prefix product  * suffix product

    public static int[] product(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] output = new int[n];

        prefix[0] = 1;
        suffix[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            output[i] = prefix[i] * suffix[i];
        }

        return output;
    }

    public static int[] prod(int[] nums) {
        int n = nums.length;
        int[] resArray = new int[n];

        resArray[0] = 1;

        for (int left = 1; left < n; left++) {
            resArray[left] = resArray[left - 1] * nums[left - 1];
        }

        int rightProd = 1;

        for (int right = n - 1; right >= 0; right--) {
            resArray[right] *= rightProd;
            rightProd *= nums[right];
        }

        return resArray;
    }

    public static void main(String[] args) {


        int[] prod = ProdOfArray.product(new int[]{1, 2, 4, 6});
        int[] prod1 = ProdOfArray.prod(new int[]{1, 2, 4, 6});
        System.out.println(Arrays.toString(prod1));

    }
}
