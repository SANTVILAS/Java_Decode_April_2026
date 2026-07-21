package module01_Array;

import java.util.HashSet;
import java.util.Set;

public class Test26_Remove_Duplicates_From_Array_Using_Space_Set {

    public static void removeDuplicateUsingSet(int arr[]) {

        //create set and iterate and check value is oresent or not
        Set<Integer> set = new HashSet<>();

        for(Integer x:arr){

            if(!set.contains(x)){
                set.add(x);
            }else {
               continue;
            }
        }
        set.forEach(System.out::println);



    }

    static void main() {

        int arr[] = { 1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 9 };
        removeDuplicateUsingSet(arr);


    }

}


