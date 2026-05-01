package module08_Assignment;

import java.lang.invoke.CallSite;
import java.util.*;

public class Test02_RemoveDuplicates {

public static List<Integer> removedDuplicate(List<Integer> list){


    Set<Integer> set = new HashSet<>();
    List<Integer> result = new ArrayList<>();

    for(Integer elem : list){
        if(!set.contains(elem)){
            set.add(elem);
        }else{
            result.add(elem);
        }
    }

    System.out.println("Set to removed duplicate"+set);
return result;
}


    static void main() {


        java.util.List<Integer> list =Arrays.asList(1,1,2,2,2,5,6,6,7);

        System.out.println("===========================================");

        List<Integer> anslist = removedDuplicate(list);
        System.out.println(anslist);

    }
}
