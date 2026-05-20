package module10_Streams.section02_conversions;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;

public class Test01_Convert_Array_String {

    static void main() {


        String names[] = { "sant", "vilas", "keshari", "Gupta", "Monu" };
        java.util.stream.Stream<String> stream1 =Stream.of(names);

        stream1.forEach(x-> System.out.println(x));
    }

}
