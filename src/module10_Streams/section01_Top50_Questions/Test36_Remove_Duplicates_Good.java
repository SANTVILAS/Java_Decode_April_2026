package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test36_Remove_Duplicates_Good {

    static void main() {

        List<Integer> listOfInteger = Arrays.asList(1, 2, 2, 3, 7, 7, 5, 6, 9, 9);

        Set<Integer> set = new HashSet<>();

        java.util.Set<Integer> removedDuplicate =listOfInteger.stream().filter(x->!set.add(x)).collect(Collectors.toSet());

        System.out.println(removedDuplicate);
    }
}
