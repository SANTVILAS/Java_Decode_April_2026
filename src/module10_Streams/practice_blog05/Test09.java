package module10_Streams.practice_blog05;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

///Use flatMap to create a List<String> of all individual words from a list of sentences.
public class Test09 {

    static void main() {

        List<String> sentences = Arrays.asList("Hello world", "Java 8 Streams", "flatMap example");

        List<String> words = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());

        System.out.println(words);
// Output: [Hello, world, Java, 8, Streams, flatMap, example]
    }
}
