package module01_Array;

import java.util.Arrays;

public class Test10_Basic_operation_ArrayList_Sort_Method {

    public static void main(String[] args) {
      int arr[] = {90,100,40,5,30,20,50};

      for(int elm:arr){
          System.out.print(elm+" ");
      }
        System.out.println();
        Arrays.sort(arr);

      for(int i=0;i<arr.length;i++){
          System.out.print(arr[i]+" ");

      }

    }
}
