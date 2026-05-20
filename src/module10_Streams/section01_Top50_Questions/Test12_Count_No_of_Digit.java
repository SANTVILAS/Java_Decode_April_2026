package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test12_Count_No_of_Digit {

    static void main() {

        List<Integer> list = Arrays.asList(5, 6, 3, 4, 5, 4, 3, 5, 6, 7, 7, 3, 5);
        Map<Integer, Long> map = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);

    }
}