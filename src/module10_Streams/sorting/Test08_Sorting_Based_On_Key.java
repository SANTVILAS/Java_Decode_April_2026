package module10_Streams.sorting;

import java.util.HashMap;
import java.util.Map;

public class Test08_Sorting_Based_On_Key {


  /*  Map -> entrySet -> stream -> comparingByValue*/
/*
    Don’t remember syntax line-by-line. Remember patterns:

    List sort → stream().sorted()
    Map sort → entrySet().stream().sorted()
    Grouping → groupingBy()
    Count → counting()*/
    static void main() {

        Map<String, Integer> map = new HashMap<String, Integer>();

        map.put("b", 3);
        map.put("a", 1);
        map.put("c", 2);

        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach((System.out::println)); //Remember

        System.out.println("==============================================");

        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);



    }
}
