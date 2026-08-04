package module02_String;

public class Basic00_Immutablility {

    static void main() {

        String s = new String("sant");
        s.concat("java");
        System.out.println(s);

        String s1 = new String("sant");
        s1 = s1.concat("java");
        System.out.println(s1);
    }
}
