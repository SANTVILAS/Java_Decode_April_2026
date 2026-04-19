package module02_String;

public class Tets17_StringBuider_Append {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");
        System.out.println(sb.toString());

        char[] ch= {'a','b','c'};
        sb.append(ch);
        System.out.println(sb.toString());

         sb.append(123);
        System.out.println(sb.toString());
    }
}
