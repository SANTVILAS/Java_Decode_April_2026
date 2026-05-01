package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;

interface  interf{
    void m1();
}

class Demo implements interf{
    @Override
    public void m1() {
        System.out.println("m1 method implementation");
    }
}


public class Test01_Without_Lambda_Expression {

    public static void main(String[] args) {
        interf i = new Demo();
        i.m1();
    }
}
