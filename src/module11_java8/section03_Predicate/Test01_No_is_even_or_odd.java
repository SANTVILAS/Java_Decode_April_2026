package module11_java8.section03_Predicate;

import java.util.function.Predicate;

public class Test01_No_is_even_or_odd {

    static void main() {


        Predicate<Integer> P1 = I->I%2==0;
        System.out.println(P1.test(10));
    }
}
