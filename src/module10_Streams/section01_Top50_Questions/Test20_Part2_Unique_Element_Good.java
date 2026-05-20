package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test20_Part2_Unique_Element_Good {

    static void main() {

        String str="ilovejavatechie";

       String[] arr= str.split("");


        java.util.Map<String,Long> map =Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        java.util.List<String> unique_Elem =map.entrySet().stream().filter(x->x.getValue()==1).map(Map.Entry::getKey).collect(Collectors.toList());

        unique_Elem.forEach(x-> System.out.println(x));


    }
}
