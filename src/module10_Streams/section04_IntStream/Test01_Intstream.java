package module10_Streams.section04_IntStream;

import java.util.stream.IntStream;

public class Test01_Intstream {

    static void main() {


        IntStream.range(1,100).forEach(x-> System.out.println(x));
        System.out.println();

        IntStream.rangeClosed(1,100).forEach(x-> System.out.println(x));
    }
}
