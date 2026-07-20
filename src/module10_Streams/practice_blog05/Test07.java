package module10_Streams.practice_blog05;


import java.util.Arrays;
import java.util.List;

//  . Check if all elements in a List<Integer> are positive.
public class Test07 {

    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

       boolean allpositive= numbers.stream().allMatch(n->n>0);

        System.out.println(allpositive);


    }
}
