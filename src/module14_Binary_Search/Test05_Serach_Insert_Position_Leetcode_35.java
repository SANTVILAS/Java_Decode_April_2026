package module14_Binary_Search;

public class Test05_Serach_Insert_Position_Leetcode_35 {


    public static int searchInsertBruteForce(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){

            if(nums[i]>=target){
                return i;
            }
        }

        return nums.length;
    }



    public static int searchInsert(int[] nums, int target) {

         //
        int low = 0;
        int high = nums.length -1;


        while(low <= high){

            int mid = low + (high - low) / 2;

            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        return low; // this is imp line
    }

    public static void main(String[] args) {

      /*  int arr[] ={1,3,5,6};*/

        int arr[] = {1,2,4,4,5,7,9};

        int ans1 = searchInsertBruteForce(arr, 5);
        int ans2 = searchInsert(arr, 5);

        System.out.println(ans1);
        System.out.println(ans2);
    }

}
