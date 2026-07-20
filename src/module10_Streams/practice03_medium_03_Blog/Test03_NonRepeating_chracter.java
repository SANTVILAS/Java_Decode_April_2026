package module10_Streams.practice03_medium_03_Blog;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test03_NonRepeating_chracter {

    static void main() {

        String str = "qwertyuioppoiuytrewqacavcdebbb";

        String[] str1=str.split("");

        Map<String, Long> mapAns=Arrays.stream(str1)
                .collect(Collectors.groupingBy(item->item,LinkedHashMap::new,Collectors.counting()));


        mapAns.entrySet()
                .stream()
                .filter(e->e.getValue()==1)
                .map(Map.Entry::getKey).findFirst().orElse(null);


        //improve version

        System.out.println("=========================================");

        Character result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(result);


    }
}
