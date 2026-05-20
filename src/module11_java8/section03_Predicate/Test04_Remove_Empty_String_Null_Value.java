package module11_java8.section03_Predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Test04_Remove_Empty_String_Null_Value {

    static void main() {

        String[] names = { "Durga", "", null, "Sant", "vilas" };
        Predicate<String> p3 = S->S!=null && S.length()!=0;

        List<String> newList = new ArrayList<>();
        for(String x:names){
            if(p3.test(x)){
                System.out.println(x);
            }
        }
    }
}
