package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;


/*
interface interf2{

    public int add(int a,int b);
}


class Demo2 implements interf2 {
    public int add(int a, int b) {
        return a+b;
    }

}

public class Test02 {

    public static void main(String[] args) {
        interf2 i = new Demo2();
        int ans = i.add(2,4);
        System.out.println(ans);
    }

}*/

interface iterf {
    public int add(int a, int b);
}
public class Test02{
    static void main() {

        iterf i = (a,b)-> a+b;
        int ans=i.add(2,5);
        System.out.println(ans);
    }
}