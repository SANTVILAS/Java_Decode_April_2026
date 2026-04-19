package module02_String;

public class Test13_String_Builder {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb.length());

        StringBuilder str = new StringBuilder(10);
        System.out.println(str.length());

        StringBuilder sb1 = new StringBuilder();
        System.out.println("Default capacity of StringBuilder: " + sb1.capacity());
        System.out.println(sb1.capacity());
    }
}
