package module10_Streams.section04_IntStream;

import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Test03_Aggregate_Function {

    static void main() {

        int sum= IntStream.rangeClosed(1, 50).sum();

        java.util.OptionalInt optionalInt =IntStream.rangeClosed(1,100).max();

        if(optionalInt.isPresent()){
            System.out.println(optionalInt.getAsInt());
        }

        OptionalDouble optionalDouble= LongStream.range(1, 51).average();
        System.out.println(optionalDouble.isPresent() ? optionalDouble.getAsDouble():0);

    }
}
