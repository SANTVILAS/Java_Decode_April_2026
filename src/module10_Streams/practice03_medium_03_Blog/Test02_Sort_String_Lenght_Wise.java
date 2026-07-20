package module10_Streams.practice03_medium_03_Blog;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test02_Sort_String_Lenght_Wise {

    public static void main(String[] args) {
        List<String> list=Arrays.asList("Harry", "Potter", "Ron", "Weasley", "Hermione", "Granger");
        List<String> list1=list.stream().sorted(Comparator.comparingInt(String::length)).toList() ;


        System.out.println(list1);
    }
}


