package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.List;
import java.util.stream.Collectors;

public class Test11_Even_And_Odd {

/*
    Whenever you see:

            "Split a collection into exactly two groups based on a condition."

    your first thought should be:

            ✅ Collectors.partitioningBy()
*/

    static void main() {

        List<Integer> nums = List.of(1,2,3,4);

       java.util.Map<Boolean,List<Integer>> map = nums.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(map);

    }
}
