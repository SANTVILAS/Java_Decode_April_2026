package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.List;


/*
.mapToInt(x -> x * x)

Converts stream into:

IntStream

And IntStream supports:

sum()
average()
max()
min()

    🔥 Interview Answer

mapToInt() converts Stream<Integer> into IntStream, which provides specialized numeric operations like sum() and
avoids boxing/unboxing overhead.
*/

public class Test22_Sum_Square_Of_Even_Number_Good {

    static void main() {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

int ans=numbers.stream()
                .filter(x->x%2==0)
                .mapToInt(x->x*x)
                .sum();

        System.out.println(ans);
    }
}
