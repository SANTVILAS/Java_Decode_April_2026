package module10_Streams.practice_blog05;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Group List<Integer> by their evenness. (even or odd)
public class Test05 {

    static void main() {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        java.util.Map<Boolean,List<Integer>> grouped =numbers.stream().collect(Collectors.groupingBy(n->n%2==0));

        System.out.println(grouped);

    }

}
