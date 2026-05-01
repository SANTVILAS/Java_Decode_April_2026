package module10_Streams.sorting;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test10_count_chracter_and_sort_basis_of_key {
/*
*//*    ✅ Why Your Code Failed
❌ Wrong
    char[] arr = str.toCharArray();*//*
Arrays.stream(arr)

    No Arrays.stream(char[]) method exists.
    */
    static void main() {

        String str = "ssssssddddffffggghhhh";
             String[] arr =str.split("");

        /*char[] arr=str.toCharArray();  this we can not use


        java.util.Map<String,Long> map =Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));*/

  //      map.forEach(System.out::println);
        java.util.Map<String,Long> map =Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(map);

        //or else we can use char()
        System.out.println("==============================");
        java.util.Map<Character,Long> map1 =str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(map1);

        //sorting By Map

        System.out.println("Sorting based on key Using map");

        map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);


        //approach -1 by list
        System.out.println("Sorting by List");
        List<String> answer= Arrays.stream(arr).sorted((I1, I2)->I1.compareTo(I2)).collect(Collectors.toList());
        System.out.println(answer);

    }

}
