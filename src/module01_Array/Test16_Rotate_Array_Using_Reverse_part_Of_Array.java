package module01_Array;



public class Test16_Rotate_Array_Using_Reverse_part_Of_Array {



   /* public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k = 3;
        rotate(arr,k);
        for(int i : arr){
            System.out.print(i+" ");
        }
    }

    public static void rotate(int[] nums, int k) {
        k = k % nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }

    private static void reverse(int[] nums,int start,int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
*/

    public static void rotate(int n, int arr[], int k) {
        k = k % arr.length;
        reverse(arr, 0, n - k - 1);
        reverse(arr, n - k, n - 1);
        reverse(arr, 0, n - 1);

    }

    public static void reverse(int arr[], int start, int end) {

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }


    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60, 70};
        int n = arr.length;
        int k = 3;
        rotate(n, arr, k);
        for (int i : arr) {
            System.out.print(i + " ");
        }


    }
}
