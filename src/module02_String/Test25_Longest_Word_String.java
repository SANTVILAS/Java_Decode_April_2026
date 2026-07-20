package module02_String;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test25_Longest_Word_String {


    static void main() {

        String str = "Hello name is programming";
        String longestWord = Arrays.stream(str.split(" "))
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        System.out.println("Longest Word : " + longestWord);

    }

}
