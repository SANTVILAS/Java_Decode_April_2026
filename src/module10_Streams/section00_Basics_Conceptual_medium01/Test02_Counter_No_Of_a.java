package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.stream.Stream;

public class Test02_Counter_No_Of_a {

    static void main() {

        long count = Stream.of("Java", "Spring", "Boot")
                .filter(s->s.contains("a"))
                .count();

        System.out.println(count);


        System.out.println("========================");





    }



}
