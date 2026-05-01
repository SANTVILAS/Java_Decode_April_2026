package module10_Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;





public class Test04_NumberTimeOfEach_Word_Occure {

    public static void main(String[] args) {

        String str = "I love love java Techie";

        String[] arr = str.split(" ");

        for (String elem : arr) {
            System.out.print(elem + " ");
        }

        System.out.println();

        Map<String, Long> map = Arrays.stream(arr)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

       /* map.forEach((key, value) ->
                System.out.println(key + " = " + value));*/
    }
}