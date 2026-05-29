package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;


/*
Golden Rule

Whenever you hear:

highest
        largest
maximum
        longest
oldest

think:

max()

with:

        Comparator.comparing(...)
*/



public class Test01_longestStream_from_List {
    static void main() {


       /* Optional<String> maxLengthString =

                list.stream()

                        .max(Comparator.comparing(
                                str -> str.length()
                        ));

        System.out.println(maxLengthString);*/




        List<String> list = Arrays
                .asList("apple", "banana", "cherry", "date", "grapefruit");


        java.util.Optional<String> maxLengthString =list.stream().max(Comparator.comparing(String::length));

        System.out.println(maxLengthString.orElse("Nothing"));
    }

}
