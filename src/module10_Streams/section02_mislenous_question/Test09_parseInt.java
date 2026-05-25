package module10_Streams.section02_mislenous_question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test09_parseInt {

    static void main() {

        List<String> amounts = Arrays.asList("100", "200", "300");

        java.util.List<Integer> ans =amounts.stream().map(Integer::parseInt).collect(Collectors.toList());

        System.out.println(ans);
    }
}
