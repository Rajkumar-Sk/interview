package Arrays.binarysearch.medium;

public class FirstNLastPos {

    public static int findFirst(int[] nums, int k) {
        int ans = -1;
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < k) {
                left = mid + 1;
            }

            if (nums[mid] == k) {
                ans = mid;
                right = mid - 1;
            }

            if (nums[mid] > k) {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static int findLast(int[] nums, int k) {
        int left = 0;
        int right = nums.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < k) {
                left = mid + 1;
            }

            if (nums[mid] == k) {
                ans = mid;
                left = mid + 1;
            }

            if (nums[mid] > k) {
                right = mid - 1;
            }
        }

        return ans;
    }


    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 8, 8, 8, 8, 9};
        int k = 8;
        int firstOccurrence = FirstNLastPos.findFirst(nums, k);
        int lastOccurrence = FirstNLastPos.findLast(nums, k);
        System.out.println(firstOccurrence +", "+ lastOccurrence);
    }
}
