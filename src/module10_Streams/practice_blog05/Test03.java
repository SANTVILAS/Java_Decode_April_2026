package module10_Streams.practice_blog05;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//3. Given List<String>, Return String concatenating all Strings of List.
public class Test03 {


/*    Convert List<String> to a single String
.collect(Collectors.joining())

    Output:

    applebananacherry
    Join with delimiter
            .collect(Collectors.joining(", "))

    Output:

    apple, banana, cherry*/


    static void main() {

        List<String> words = Arrays.asList("apple", "banana", "cherry");


        String result=words.stream().collect(Collectors.joining(","));

        System.out.println(result);

    }


}
