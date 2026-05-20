package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test11_countEachCharacter {

    static void main() {

        String s = "abbcadab";
        String[] arr=s.split("");


        java.util.Map<String,Long> map =Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(map);

        System.out.println("=============================================");



        Map<Character,Long> mapAns=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        mapAns.entrySet().forEach(System.out::println);

    }
}
