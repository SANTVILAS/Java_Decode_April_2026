package module10_Streams.section02_mislenous_question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test5_For_Each {

    static void main() {

        List<Integer> l=new ArrayList<Integer>();

        l.add(10);
        l.add(20);
        l.add(30);
        l.forEach(x-> System.out.println(x));

        List<String> l2= Arrays.asList("AA","BB","CC","DD","FF","EE");
        l2.stream().forEach(System.out::println);


    }
}
