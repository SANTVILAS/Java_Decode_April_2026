package module10_Streams.practice_blog05;
//https://medium.com/@ketan.patel_46870/mastering-java8-stream-programming-questions-8e410760ca60

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//Find the maximum value in the List<Integer>
public class Test01 {
    static void main() {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);


        //java.util.Optional<Integer> max =numbers.stream().max((I1, I2)->I1>I2? 1:-1);


        java.util.Optional<Integer> max=numbers.stream().max((I1,I2)->I1.compareTo(I2));
        System.out.println(max);


    }

}