package module10_Streams.section08_Max_Min;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test01_Longest_String_From_ArrayOfString {

    static void main() {
        List<String> list = Arrays
                .asList("apple", "banana", "cherry", "date", "grapefruit");

       // Optional<String> max=list.stream().max(Comparator.comparing(s->s.length()));
        Optional<String> max=list.stream().max(Comparator.comparing(String::length));
        System.out.println(max);

    }
}
