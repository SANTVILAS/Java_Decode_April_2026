package module11_java8.section03_Predicate;

import java.util.function.Predicate;

public class Test06_Start_String_With_K {
    static void main() {



        String[] names= {"Sunny","Kajal","Mallika","KK","Katrina"};

        Predicate<String> p1 = s->s.startsWith("K");

        for(String s:names){
            if(p1.test(s)){
                System.out.println(s+" ");
            }
        }

    }
}
