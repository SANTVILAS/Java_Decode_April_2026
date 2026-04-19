package module01_Array;

import static java.util.Collections.swap;

public class Test15_ReverseArrayWithout_USing_Extra_Array_Method2_Two_Pointer_Technique {

    public static void swap(int arr[], int i,int j){


        int temp = arr[i];
        arr[i] =arr[j];
        arr[j] = temp;
    }

    public static void reverseArray(int arr[]){

        int n = arr.length;
        int i=0;
        int j=n-1;

        //agar part of array ko swap krna hai to h i and j  index ko us part according set krna hai

        //i =2 and j = 5 to swap 2,3,4,5 ko swap krna hai to i=2 and j=5

        while(i<j){

            swap(arr,i,j);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {

     int arr[] ={1,2,3,4,5,6,7,8,9,10};
      reverseArray(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
