package module14_Binary_Search;

public class Test06_Return_Index_In_Rotated_Sorted_Array {


    public static int search(int[] nums, int target) {


        //we need to figure it out mid lies on left or right sorted array

        int low= 0;
        int high = nums.length-1;

        while (low <= high){

            int mid = low + (high - low) / 2;

          if(nums[mid] == target){
              return mid;
          }




        }
        return -1;
    }

    static void main() {
    int arr[] = {4,5,6,7,0,1,2};

        System.err.println(search(arr, 0));

    }
}
