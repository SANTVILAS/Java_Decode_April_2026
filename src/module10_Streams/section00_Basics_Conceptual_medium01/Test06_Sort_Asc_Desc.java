package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test06_Sort_Asc_Desc {

    static void main() {

        List<Integer> nums = Arrays.asList(5,2,9,1);

        List<Integer> sorted=nums.stream().sorted().collect(Collectors.toList());

        System.out.println(sorted);

        //sort it in desc

        List<Integer> sortedDesc = nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sortedDesc);
    }
}
