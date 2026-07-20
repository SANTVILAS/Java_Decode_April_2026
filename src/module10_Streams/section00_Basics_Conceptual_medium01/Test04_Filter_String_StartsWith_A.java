package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Arrays;
import java.util.List;

public class Test04_Filter_String_StartsWith_A {

    static void main() {

        List<String> names = Arrays.asList("Amit","Bob","Anu");

        names.stream().filter(s->s.startsWith("A"))
                .forEach(System.out::println);

    }
}
