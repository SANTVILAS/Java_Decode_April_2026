package module11_java8.section03_Predicate;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Test07_Start_String_With_K {
    static void main() {
        String[] names= {"Sunny","Kajal","Mallika","KK","Katrina"};
        Predicate<String> P1 = S->S.charAt(0)=='K';
        ArrayList<String> l = new ArrayList<String>();
        for(String name:names) {
            if(P1.test(name)) {
                l.add(name);
            }
        }

        System.out.println(l);
    }

}
