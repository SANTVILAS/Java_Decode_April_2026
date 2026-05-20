package module10_Streams.section02_mislenous_question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test01_FromArray_StartWith_a_EndWith_c {

    static void main() {
        String arr[]= {"abc","cde","acd","aec","xyz"};



       // java.util.List<String> list =Arrays.stream(arr).filter(x->x.startsWith("a")).filter(x->x.endsWith("c")).collect(Collectors.toList());
         //  System.out.println(list);

        Arrays.stream(arr)
                .filter(x->x.startsWith("a"))
                .filter(x->x.endsWith("c"))
                .sorted()
                .forEach(System.out::println);



    }
}
