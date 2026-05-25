package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.List;

public class Test14_Count_Number_Character_From_Each_String_Good {

    static void main() {

        List<String> list = Arrays.asList("apple", "banana", "orange", "grape", "melon");
        char targetChar = 'a'; // Character to count occurrences of

        // Count occurrences of the target character
        long count = list.stream()
                .flatMapToInt(String::chars) // Convert each string to an IntStream of characters
                .filter(ch -> ch == targetChar) // Filter for the target character
                .count(); // Count the matching characters

        System.out.println("Number of occurrences of '" + targetChar + "': " + count);

    }
}


/*
list.stream()
    .flatMap(str -> Arrays.stream(str.split("")))
        .forEach(System.out::println);*/


/*
list.stream()
    .flatMap(str -> str.chars()
                       .mapToObj(c -> String.valueOf((char) c)))
        .forEach(System.out::println);
*/
