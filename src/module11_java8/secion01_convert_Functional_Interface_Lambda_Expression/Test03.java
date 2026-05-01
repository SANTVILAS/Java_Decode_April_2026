package module11_java8.secion01_convert_Functional_Interface_Lambda_Expression;

interface inter{
    public int getLength(String s);
}

public class Test03 {




    static void main() {

        inter i = (s)->s.length();
        int ans=i.getLength("hello");

        System.out.println(ans);

    }
}
