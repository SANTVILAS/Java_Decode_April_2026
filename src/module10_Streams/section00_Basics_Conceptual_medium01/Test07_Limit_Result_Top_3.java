package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test07_Limit_Result_Top_3 {

    static void main() {


        List<Integer> nums = Arrays.asList(10,20,30,40);
        List<Integer> top3 = nums.stream().limit(3).collect(java.util.stream.Collectors.toList());
        System.out.println(top3);

        //How to skipp first n idem

        List<Integer> skipsFirst2 = Arrays.asList(10,20,30,40);
        List<Integer> skipped = skipsFirst2.stream().skip(2).collect(Collectors.toList());
        System.out.println(skipped);


        //count no element

        long count = Stream.of(5, 6, 7).count();

        System.out.println(count);


    }
}
