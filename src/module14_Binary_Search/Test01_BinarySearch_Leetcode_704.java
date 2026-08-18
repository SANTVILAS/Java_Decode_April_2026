package module14_Binary_Search;

public class Test01_BinarySearch_Leetcode_704 {


    public static int search(int[] nums, int target) {

        //initilize var

        int left =0;
        int right = nums.length-1;

        while(left <= right){

            int mid = left + (right - left) / 2 ;


            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]<target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return -1;

    }

    static void main() {


        int arr[] ={-1,0,3,5,9,12};

        int index= search(arr,9);

        System.out.println(index);

    }
}
