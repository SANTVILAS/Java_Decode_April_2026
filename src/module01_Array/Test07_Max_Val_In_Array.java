package module01_Array;

public class Test07_Max_Val_In_Array {

    public static void main(String[] args) {

     int [] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
     int n = arr.length;
     int mx= arr[0];


     // from 1 to n-1 because we have already consider 0th index as max value

     for(int i=1;i<n;i++){
         if(arr[i]>mx){
            mx = arr[i];
         }
     }

        System.out.println("Max value in array is : "+mx);
    }
}
