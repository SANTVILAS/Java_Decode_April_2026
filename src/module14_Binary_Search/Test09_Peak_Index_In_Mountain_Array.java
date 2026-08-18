package module14_Binary_Search;
//https://leetcode.com/problems/peak-index-in-a-mountain-array/description/
public class Test09_Peak_Index_In_Mountain_Array {

    public static int peakIndexInMountainArray(int[] arr) {
        //Contrain  3 <= arr.length <= 105

        int n = arr.length;
        int low =1;
        int high = arr.length -2 ;

        while(low<=high){

            int mid = low + (high - low) / 2;

            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                 return mid;
            }else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                low = mid + 1;
            }else{
                high = mid - 1;
            }

        }
       return  -1;
    }

    static void main() {
     int arr[] ={0,2,1,0};
        int result=peakIndexInMountainArray(arr);

        System.out.println(result);
    }
}
