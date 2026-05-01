package module10_Streams.sorting;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test13_Simple_Number_Sorting {

    static void main() {

        List<Integer> list = Arrays.asList(-9, -18, 0, 25, 4);
        java.util.List<Integer> sortedList =list.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedList);
    }
}
