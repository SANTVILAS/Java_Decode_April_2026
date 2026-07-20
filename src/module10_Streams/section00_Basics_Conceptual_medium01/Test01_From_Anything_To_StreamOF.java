package module10_Streams.section00_Basics_Conceptual_medium01;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

//from 1 to 18 followe below blog medium

//https://medium.com/@gainilaxman5/50-hands-on-java-stream-examples-you-cant-miss-interview-style-856c50e4423b
public class Test01_From_Anything_To_StreamOF {

    static void main() {

        List<String> list = Arrays.asList("a", "b", "c");
        Stream<String> stream = list.stream();
        System.out.println(stream);

       /* Theory: Streams process data without modifying the original collection (immutability-friendly).*/


        //convert array into stream
        String[] arr = {"sant","vilas"};
        Stream<String> arrStream = Arrays.stream(arr);


        //Stream.of() is used when you want to create a stream directly from a few values or objects, rather than from a collection.

        Stream<Integer> s = Stream.of(1, 2, 3);

//        /
     //   Theory: Quick stream creation for fixed values.


    }
}
