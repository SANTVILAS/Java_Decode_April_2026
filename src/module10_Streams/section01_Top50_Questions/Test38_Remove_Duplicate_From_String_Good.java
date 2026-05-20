package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Test38_Remove_Duplicate_From_String_Good {

    static void main() {

        List<String> list= Arrays.asList("abc","xyz","asd","abc","xyz");


        java.util.List<String> list11 =list.stream().filter(x-> Collections.frequency(list,x)>1).collect(Collectors.toList());

        System.out.println(list11);

    }
}
