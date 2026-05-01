package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;


interface interf3{
    public int squareOfNo(int num);
}

public class Test04 {

    static void main() {
      interf3 i = (num)->num*num;
      int ans=i.squareOfNo(10);
        System.out.println(ans);


    }
}
