package module10_Streams.section02_mislenous_question;

import java.util.stream.Stream;

public class Test03_tets {
    public static void main(String[] args) {
            Stream.iterate(1, x->x+1)
                    .filter(x->x.toString().contains("5"))
                    .limit(10)
                    .forEach(System.out::println);

        }
}
