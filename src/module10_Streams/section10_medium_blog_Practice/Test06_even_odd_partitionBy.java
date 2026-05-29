package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//retrun type Map and partitionBy always create 2 groups and key shold be Boolean

public class Test06_even_odd_partitionBy {

    static void main() {
        List<Integer> partitioned = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);


        java.util.Map<Boolean,List<Integer>> partitionElement =partitioned.stream()
                .collect(Collectors.partitioningBy(n->n%2==0));

        System.out.println("Even Numbers : "
                + partitionElement.get(true));

        System.out.println("Odd Numbers : "
                + partitionElement.get(false));

    }
}
