package module02_String;

public class Test12_Equals_And_Sign_Equal {


    public static void main(String[] args) {

        String s ="abcxyz";
        String a="abcxyz";

        String c ="abc";
        c  = c+"xyz";

        System.out.println(s==a); //true
        System.out.println(s.equals(a)); //true

        System.out.println(s==c); //false
        System.out.println(s.equals(c)); //true
    }
}
