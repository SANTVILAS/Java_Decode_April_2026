package module10_Streams.section05_Filter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test04_No_greater_Than_9 {

    static void main() {
        List<Integer> list1= Arrays.asList(1,2,3,5,67,8,9,054,56,7,788,5445,44);
         java.util.List<Integer> newList =list1.stream().filter(x->x>9).collect(Collectors.toList());

        System.out.println(newList);
    }
}
