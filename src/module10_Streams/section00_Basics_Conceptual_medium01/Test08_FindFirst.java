package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.stream.Stream;

public class Test08_FindFirst {

    static void main() {

      java.util.Optional<Integer> first =  Stream.of(9,6,5).findFirst();

     //findFirst() is safe (Optional) and short-circuits.
        System.out.println(first);



    }
}
