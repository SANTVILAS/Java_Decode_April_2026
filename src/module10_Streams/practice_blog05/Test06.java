package module10_Streams.practice_blog05;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Sort a List<String> in reverse alphabetical order.
public class Test06 {

    static void main() {

        List<String> words = Arrays.asList("apple", "banana", "cherry");

        //aphlabetical oder me means sort krna hai jo defualt natural sorting order hota hai, agr revserde krna hai
        // toh mujhe Comaparator.reverseOder() method k bare me pta hona chiye


        List<String> sortedWords = words.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(sortedWords);
    }
}
