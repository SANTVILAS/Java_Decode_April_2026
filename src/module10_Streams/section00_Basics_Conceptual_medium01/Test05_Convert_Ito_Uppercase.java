package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test05_Convert_Ito_Uppercase {

    static void main() {

        List<String> names = Arrays.asList("john","jane");

        java.util.List<String> up =names.stream()
                .map(s->s.toUpperCase())
                //.map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(up);


    }
}
