package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test18_Unmofiable_List {

    static void main() {

        List<Integer> list = Stream.of(1,2,3)
                .collect(Collectors.toUnmodifiableList());

    }
}
