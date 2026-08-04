package module12_Recursion;

public class Test11_Binary_Serach_Leetcode_704 {
    public static int search(int[] nums, int target) {
   //need to write helper function

      return binarySerach(nums,0,nums.length-1,target);

    }

    public static int binarySerach(int nums[],int left,int right,int target){
        //base case
        if(left>right){
            return -1;
        }
        int mid = left + (right-left)/2;

        if(nums[mid]==target){
            return mid;
        }else if(nums[mid]<target){
            return binarySerach(nums,mid+1,right,target);
        }else{
            return binarySerach(nums,left,mid-1,target);
        }


    }


    static void main() {
      int arr[] = {1,2,3,4,5,6};
        int ans=search(arr,5);
        System.out.println(ans);

    }
}
