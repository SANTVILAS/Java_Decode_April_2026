package module01_Array;

import java.util.Arrays;

public class Test20_Move_Zero_End {

    public static void pushZeroToTheEnd1(int arr[]){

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
    }


    public static void main(String[] args) {

      /*  int[] arr = {0,1,0,3,12};

        int count = 0;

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

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }*/

        int arr[] = { 3, 0, 2, 5, 0, 0, 3 };
        pushZeroToTheEnd1(arr);

        System.out.println(Arrays.toString(arr));
    }
}
