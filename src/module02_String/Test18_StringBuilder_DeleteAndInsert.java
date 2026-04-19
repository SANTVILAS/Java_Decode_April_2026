package module02_String;

public class Test18_StringBuilder_DeleteAndInsert {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello World");
        sb.delete(5, 11);
        System.out.println(sb); // Output: Hello

        sb.deleteCharAt(1);
        System.out.println(sb); // Output: Hllo
        sb.insert(1, "e");
        System.out.println(sb); // Output: Hello

        sb.insert(5, " World");
        System.out.println(sb); // Output: Hello World



    }
}
