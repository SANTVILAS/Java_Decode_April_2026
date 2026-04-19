package module01_Array;

import java.sql.SQLOutput;
import java.util.Arrays;

public class Test12_Deep_Copy_From_ArrayList {

    public static void main(String[] args) {

        int arr[] = {90, 100, 40, 5, 30, 20, 50};

        for (int elem : arr) {
            System.out.print(elem + " ");
        }

        int brr[] = Arrays.copyOf(arr, arr.length);// yahan par arr ka pura data copy ho jayega brr me
        //yahan par arr ka reference copy nhi hoga brr me, brr me
        brr[0] = 1000;

        System.out.println();
        for (int elem : brr) {
            System.out.print(elem + " ");
        }

        System.out.println();


        System.out.println(arr[0]);


        //second methof of deep copy

        System.out.println("====second method of deep copy=====");

        //New array create karo, jisme arr ke data ko copy karna hai
        int crr[] = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            crr[i]=arr[i];

        }
        crr[0]=2000;

        System.out.println(crr[0]);



    }
}
