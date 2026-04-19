package module01_Array;

public class Test17_Sort_0_1_2_Sort_Colour_Leetcode {


    public static void DuchFlag(int arr[]) {

      int n= arr.length;

      int low=0;
        int mid=0;
        int high=n-1;

      while(mid<=high){

          //yahan 3 case banenge

   if(arr[mid]==0){
       //swap low and mid
       int temp = arr[low];
       arr[low]=arr[mid];
       arr[mid]=temp;

       low++;
       mid++;
   }
   else if(arr[mid]==1){
       mid++;
   }
   else{//arr[mid]==2 , hign and mid ko swap krna hoga
       //swap mid and high
       int temp = arr[mid];
       arr[mid]=arr[high];
       arr[high]=temp;

       high--;

   }
      }
    }

    public static void main(String[] args) {

        int arr[] = {0, 1, 2, 0, 1, 2};
        DuchFlag(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");

        }

    }
}