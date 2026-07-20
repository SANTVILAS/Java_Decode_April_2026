package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.OptionalDouble;
import java.util.stream.Stream;

public class Test09_Sum {

    static void main() {

        long sum = Stream.of(3,4,56,9).mapToLong(i->i).sum();
        System.out.println(sum);

        OptionalDouble average = Stream.of(3,4,56,9).mapToLong(i->i).average();
        System.out.println(sum);

        System.out.println(average);

    }
}
