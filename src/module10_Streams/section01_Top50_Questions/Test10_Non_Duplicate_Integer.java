package module10_Streams.section01_Top50_Questions;

import java.awt.image.ImageProducer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test10_Non_Duplicate_Integer {

    static void main() {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 6, 4, 7, 8, 9, 9);


      java.util.Map<Integer,Long> map = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

       numbers.stream().filter(number->map.get(number)==1).forEach(System.out::println);

    }
}
