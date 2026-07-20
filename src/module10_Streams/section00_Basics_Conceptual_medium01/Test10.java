package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test10 {


    static void main() {
        OptionalInt max = IntStream.of(3,7,2).max();
// Result: OptionalInt[7]

        System.out.println(max);

        int product=Stream.of(2,3,4).reduce(1,(a,b)->(a*b));

        System.out.println(product);


 // How to join strings with delimiter?


        String joined = Stream.of("A","B","C").collect(Collectors.joining(","));
        System.out.println(joined);


    }

}
