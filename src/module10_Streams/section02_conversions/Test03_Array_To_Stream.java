package module10_Streams.section02_conversions;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test03_Array_To_Stream {

    static void main() {

        //that is primitive type array
        int arr[] = {1,2,3,4,5};;

        java.util.stream.IntStream stream =Arrays.stream(arr);

        stream.forEach(System.out::println);

        System.out.println("================");
        //Object type arrry

        Integer[] array ={6,7,8,9};
     //   Stream<Integer>  arrayStream =Arrays.stream(array);
        java.util.stream.Stream<Integer> arrayStream =Stream.of(array);
        arrayStream.forEach(x-> System.out.println(x));
    }
}
