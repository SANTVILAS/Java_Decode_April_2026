package module02_String;

public class Test14_String_Builder_Function {
    public static void main(String[] args) {
 /*       StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb);

        //append
        sb.append(" World");
        System.out.println(sb);

        //insert
        sb.insert(5, ",");
        System.out.println(sb);

        //replace
        sb.replace(0, 5, "Hi");
        System.out.println(sb);

        //delete
        sb.delete(2, 3);
        System.out.println(sb);

    }*/

        StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb);
        System.out.println();

        //append
        sb.append(" World");
        System.out.println(sb);

        //replace
        sb.replace(0, 5, "Hi");
        System.out.println(sb);

        //insert
        sb.insert(5,"repleced");
        System.out.println(sb);

        sb.delete(4,12);
        System.out.println(sb);


        //
       sb.reverse();
        System.out.println("Reversed String: " + sb);
        System.out.println(sb);
    }



}
