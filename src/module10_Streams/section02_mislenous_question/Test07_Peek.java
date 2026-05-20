package module10_Streams.section02_mislenous_question;

import java.util.List;

public class Test07_Peek {

    static void main() {

        List<String> names = List.of("Ram", "Kiran", "Arjun");
        names.stream().map(String::toUpperCase)
                .peek(s-> System.out.println(s))
                .forEach(System.out::println);

    }
}
