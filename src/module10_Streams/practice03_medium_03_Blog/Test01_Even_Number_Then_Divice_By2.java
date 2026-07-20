package module10_Streams.practice03_medium_03_Blog;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test01_Even_Number_Then_Divice_By2 {

    static void main() {

        List<Integer> integerList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 2, 4, 1, 3);

        List<Integer> listAns=integerList.stream()
                .filter(i->i%2==0).map(item->item/2).collect(Collectors.toList());


        System.out.println(integerList);

        ////second Highest Number

        List<Integer> numList = Arrays.asList(11, 2, 3, 5, 17, 19, 23, 32);

        Integer secondHighest = numList.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
    }
}
