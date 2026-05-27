package Arrays.binarysearch.easy;

public class FloorSortedArray {

    public static int floorInSortedArray(int[] nums, int k) {
        int left = 0;
        int right = nums.length-1;
        int ans = -1;

        while (left <= right) {

            int mid = left + (right -left) / 2;

            if(nums[mid] >= k) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4, 5, 8, 10, 10, 12, 19};
        int k = 5;
        int floor = FloorSortedArray.floorInSortedArray(nums, k);
        System.out.println(floor);
    }
}
