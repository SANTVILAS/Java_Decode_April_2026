package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;

interface interf1{
    public void m1();
}

public class Test01_With_Lambda_Expression {

    static void main() {
         interf1 i = ()-> System.out.println("Method one");
         i.m1();

    }
}
