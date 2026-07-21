package module01_Array;

import java.util.Arrays;

public class Test28_Push_Zero_To_End {

    public static void pushZeroToTheEnd(int arr[]) {

        int count =0;

        for(int i=0;i<arr.length;i++){

            if(arr[i]!=0){
                arr[count]=arr[i];
                count++;
            }
        }

        //jab tak count ki value array k lenght k babarar nhi hoti tab tak 0 daalte jao array me

        while(count<arr.length){
            arr[count]=0;
            count++;
        }


    }

    static void main() {

        int arr[] = { 3, 0, 2, 5, 0, 0, 3 };
        pushZeroToTheEnd(arr);

        System.out.println(Arrays.toString(arr));

    }
}
