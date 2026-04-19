package module02_String;

public class Test04_ToLowerCase {

    public static void main(String[] args) {

        String s ="Santvilas Keshari is a good boy";
        s.toLowerCase();
        System.out.println(s);// koi effect nahi hoga kyuki string immutable hota hai

        System.out.println(s);// abhi bhi same value print hogi

        String str = s.toLowerCase();
        System.out.println(str);// ab str ke andar lower case value store ho jayegi

        s =s.toLowerCase();
        System.out.println(s);// ab string ke andar value change ho jayegi

        //concatination

        System.out.println("Concatincation of two string");
        String a = "abc";
        String b = "def";

        String c = a.concat(b);
        System.out.println(c);

        System.out.println();

        System.out.println("Concatination of two string using + operator");
        String d = a + b;
        System.out.println(d);

        String x= "xyz";
        String y = "pqr";
        x.concat(y);
        System.out.println("koi effect nahi hoga kyuki string immutable hota hai");
        System.out.println(x);// koi effect nahi hoga kyuki string immutable hota hai

        System.out.println(x.concat(y));// concat method ke andar y pass karne se x aur y dono ka concatination ho jayega

        x=x.concat(y);
        System.out.println(x);// ab x ke andar x aur y dono ka concatination ho jay
        System.out.println(x);// ab x ke andar x aur y dono ka concatination ho jay



    }
}
