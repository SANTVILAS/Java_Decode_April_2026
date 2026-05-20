package module10_Streams.section01_Top50_Questions;

import java.util.*;

public class Test07_Removed_duplicate_and_Removed_Element {




    private static Set<Integer> removedDuplicate(List<Integer> list) {
         Set<Integer> set = new HashSet<>();
         List<Integer> duplicate = new ArrayList<>();

         for(Integer elem:list){

             if(!set.contains(elem)){
                 set.add(elem);

             }else{
                 duplicate.add(elem);  //power of else stateemnt
             }

         }
        System.out.println("Duplicate element "+duplicate);
         return set;
    }

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 1, 1, 3, 4, 5, 4, 5);

        System.out.println("===========================================");

        Set<Integer> anslist = removedDuplicate(list);

        System.out.println("Removed suplicate"+anslist);
    }

}
