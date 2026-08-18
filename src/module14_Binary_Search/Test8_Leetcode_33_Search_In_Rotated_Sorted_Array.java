package module14_Binary_Search;

public class Test8_Leetcode_33_Search_In_Rotated_Sorted_Array {

    public static int search(int[] nums, int target) {


        int left = 0;
        int right = nums.length;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            //identify left sorted and right sorted array
            if (target == nums[mid]) {
                return mid;
            }


            if (nums[left] <= nums[mid]) {
                // Left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }


    static void main() {

        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int result = search(arr, 0);
        System.out.println(result);
    }
}
