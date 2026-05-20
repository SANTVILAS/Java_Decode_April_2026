package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test16_FrequencyMethodToRemoveDuplicate {

    public static Set<Integer> removeDuplicate(List<Integer> list){
        java.util.Set<Integer> listremoveDuplicate=list.stream().filter(i-> Collections.frequency(list,1)>1).collect(Collectors.toSet());
        return listremoveDuplicate;
    }

    static void main() {
        List<Integer> list= Arrays.asList(1,2,3,2,1,3,4,6,7);
        Set<Integer> ans=removeDuplicate(list);
        System.out.println(ans);

        System.out.println("==============================");

        java.util.List<Integer> removedDuplicateUsingDistinct =list.stream().distinct().collect(Collectors.toList());
        System.out.println(removedDuplicateUsingDistinct);
    }
}
