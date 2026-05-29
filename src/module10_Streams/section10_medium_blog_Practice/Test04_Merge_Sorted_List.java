package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test04_Merge_Sorted_List {

/*    List1          List2
[1,3,5,7,9] + [2,4,6,8,10]

        ↓

        Stream.concat()

        ↓

        1,3,5,7,9,2,4,6,8,10

        ↓

        .sorted()

        ↓

                1,2,3,4,5,6,7,8,9,10

                ↓

                .collect(toList())

            ↓

    Final List*/

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);


        List<Integer> listOfInteger=Stream.concat(list1.stream(), list2.stream())
                .sorted().collect(Collectors.toList());

        System.out.println(listOfInteger);


    }

}