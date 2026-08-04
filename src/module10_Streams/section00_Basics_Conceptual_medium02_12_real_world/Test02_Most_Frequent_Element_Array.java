package module10_Streams.section00_Basics_Conceptual_medium02_12_real_world;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test02_Most_Frequent_Element_Array {

    static void main() {

        List<Integer> numbers = Arrays.asList(1, 3, 4, 3, 4, 3, 2, 3, 3, 3, 4, 4, 4);


        Optional<Map.Entry<Integer, Long>> mostFrequent=numbers
                .stream()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        mostFrequent.ifPresent(mf -> System.out.println("Most frequent  "+mf.getKey()));
    }
}
