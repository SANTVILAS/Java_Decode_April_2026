package module01_Array;

import java.util.*;

public class Test27_Remove_Duplicates_From_ArrayList_Using_Set_Method_1 {


    public static Set<Integer> removeDuplicates(List<Integer> list){

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<list.size();i++){

            if(!set.contains(list.get(i))){
                set.add(list.get(i));
            }


        }
        return set;

    }

    public static List<Integer> duplicates_Values(List<Integer> list){

        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();


        for(int elem:list){
           if(!set.contains(elem)){
               set.add(elem);
           } else{
               duplicates.add(elem);
           }

        }
        return duplicates;
    }

    static void main() {

        List<Integer> list1 = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 7, 7);
        System.out.println(removeDuplicates(list1));

        System.out.println("============================");
        //

        System.out.println(duplicates_Values(list1));
    }
}
