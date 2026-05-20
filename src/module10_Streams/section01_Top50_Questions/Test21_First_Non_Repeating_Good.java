package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test21_First_Non_Repeating_Good {

    static void main() {

        String str="ilovejavatechie";
        String[] str1=str.split("");

        java.util.Map<String,Long> map =Arrays.stream(str1).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));


        java.lang.String st =map.entrySet().stream().filter(x->x.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .get();

        System.out.println(st);
    }
}
