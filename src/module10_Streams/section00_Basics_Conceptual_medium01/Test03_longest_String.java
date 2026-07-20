package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.stream.Stream;

public class Test03_longest_String {


        public static void main(String[] args) {
            String max = Stream.of("Java", "SpringBoot", "Kafka")
                    .max(String::compareTo)
                    .orElse("");

            System.out.println(max);  // Output: SpringBoot
        }

}
