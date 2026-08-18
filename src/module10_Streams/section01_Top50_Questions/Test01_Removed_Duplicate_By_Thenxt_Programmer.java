package module10_Streams.section01_Top50_Questions;

import java.util.*;
import java.util.stream.Collectors;

public class Test01_Removed_Duplicate_By_Thenxt_Programmer {

    static void main() {
        List<Integer> list = new ArrayList<Integer>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(10);
        list.add(30);
        list.add(40);



        java.util.Set<Integer> result =list.stream().collect(Collectors.toSet());
        System.out.println(result);


        //approach-2

        List<Integer> unique_Elem = new ArrayList<>();
        Map<Integer,Integer> map =  new HashMap<>();

      for(int i=0;i<list.size();i++){
          int num = list.get(i);

          if(!map.containsKey(num)){
              map.put(num,1);
              unique_Elem.add(num);

          }
      }


        System.out.println(unique_Elem);
    }
}
