package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/*Duplicate

Frequency > 1

Non-Duplicate

Frequency == 1*/

public class Test07_Non_Duplicate_Integer {

    static void main() {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 6, 4, 7, 8, 9, 9);

        // Count the occurrences of each number
        Map<Integer, Long> frequencyMap = numbers.stream()
                .collect(Collectors
                        .groupingBy(Function.identity(), Collectors.counting())
                );


       numbers.stream().filter(number->frequencyMap.get(number)==1).forEach(System.out::println);
     //or
        System.out.println("=============================");

        //that is for duplicate element
        frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

    }
}
