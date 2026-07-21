package module01_Array;

import java.util.Arrays;

public class Test17_Sort_0_And_1 {

    /**
     * Algorithm: Counting Approach
     * Step 1: Count total number of zeros
     * Step 2: Fill first n zeros with 0, remaining with 1
     * Time: O(2n), Space: O(1)
     */


/*    Count Approach:
            1. First Pass: Traverse array and count zeros
2. Second Pass: Fill array - zeros in first positions, ones after
3. Time: O(n) - 2 passes, Space: O(1)*/

    public static void sort0And1_Method1(int arr[]){
        int countNoOfZeros =0;

        for(int i=0;i<arr.length;i++){


            if(arr[i] == 0){
                countNoOfZeros++;
            }
        }

       for(int i=0;i<arr.length;i++){
           //yahan pe fit karo 0 and 1 dono ke liye
           if(i<countNoOfZeros){
               arr[i]=0;
           }else{
               arr[i]=1;
           }

           // arr[i] = (i < countZeros) ? 0 : 1;
       }

    }

    //method 2: similar like above but

    public static void sort0And1_Method2(int arr[]){


        int countNoZeros =0;
        int countNoOfOnes =0;
   //      1. First Pass: Traverse array and count zeros and ones


        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                countNoZeros++;

            }else{
                countNoOfOnes++;
            }
        }


        //fill count of zeros and ones
        for(int i=0;i<countNoZeros;i++){

                arr[i]=0;

        }


        for(int i=countNoZeros;i<arr.length;i++){
            arr[i]=1;

        }
    }


    //sort0And1_Method3_Two_Pointer_One_Pass

    public static void sort0And1_Method3_Two_Pointer_One_Pass(int arr[]){

//        int left =0;
//        int right = arr.length-1;
//
//        while(left<right){
//
//            if(arr[left]==0){
//                left++;
//            }else if(arr[right]==1){
//                right--;
//            }else{
//                //swap
//                int temp = arr[left];
//                arr[left]=arr[right];
//                arr[right]=temp;
//                left++;
//                right--;
//            }
//        }

        int i=0;
        int j=arr.length-1;


        while(i<j){

            if(arr[i]==0){
             i++;
            }else if(arr[j]==1){
                 j--;
            }else{
               //swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j]=temp;
                i++;
                j--;
            }

        }

    }


    public static void sort0And1_Method3(int[] arr){
    // count zero method
        int count =0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[count]=arr[i];
                count++;
            }


        }

        while(count<arr.length){
           arr[count]=0;
           count++;
        }
        System.out.println(Arrays.toString(arr));
    }


    public static void main(String[] args) {

        int arr[] = {1,0,1,1,0,0,0,1,1,0,1,1,0,0};
     //   sort0And1_Method1(arr);
      //   sort0And1_Method2(arr);
        sort0And1_Method3(arr);
        //  sort0And1_Method3_Two_Pointer_One_Pass(arr);


        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

