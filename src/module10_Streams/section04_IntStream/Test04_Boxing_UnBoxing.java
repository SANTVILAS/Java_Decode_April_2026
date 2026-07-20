package module10_Streams.section04_IntStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test04_Boxing_UnBoxing {


    public static List<Integer> boxing() {
        return IntStream.rangeClosed(1, 10)
                // int
                .boxed()
                // Integer
                .collect(Collectors.toList());
    }


    public static int unBoxing(List<Integer> list) {

        return list.stream()

                //Convert Integer → int

                // or  .mapToInt(num -> num.intValue())
                .mapToInt(Integer::intValue)
                .sum();

    }

    public static void main(String[] args) {
        System.out.println("Boxing : " + boxing());
        List<Integer> list = Arrays.asList(1,4,5,8,9);
        System.out.println("UnBoxing : " + unBoxing(list));

    }
}
