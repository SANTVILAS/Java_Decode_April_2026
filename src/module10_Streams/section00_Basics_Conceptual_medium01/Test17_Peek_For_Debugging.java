package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.List;
import java.util.stream.Stream;

public class Test17_Peek_For_Debugging {

    static void main() {
        List<Integer> out = Stream.of(1,2,3)
                .peek(x-> System.out.println("debug"+x))
                .map(x->x*2)
                .toList();

        System.out.println(out);

    }
}
