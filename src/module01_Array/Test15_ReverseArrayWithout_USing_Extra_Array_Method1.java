package module01_Array;

public class Test15_ReverseArrayWithout_USing_Extra_Array_Method1 {

   //  i +j = n-1;
    //j= n-1-i;

    public static void main(String[] args) {
     int arr[]={1,2,3,4,5,6,7,8,9};

     int n = arr.length;


     for(int i=0;i<arr.length/2;i++){

         int temp = arr[i];
         arr[i] = arr[n-1-i];
         arr[n-1-i] = temp;

     }

        System.out.println("Reversed Array is :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }


    }
}
