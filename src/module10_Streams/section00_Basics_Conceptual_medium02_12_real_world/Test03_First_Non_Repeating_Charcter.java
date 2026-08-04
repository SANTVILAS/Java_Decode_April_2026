package module10_Streams.section00_Basics_Conceptual_medium02_12_real_world;

import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test03_First_Non_Repeating_Charcter {

    static void main() {

        String input = "swiss";

        Optional<Character> charAns =input.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream().filter(x->x.getValue()==1)
                .map(x->x.getKey())
                .findFirst();

        System.out.println(charAns);
    }
}
