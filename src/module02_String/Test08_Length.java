package module02_String;

public class Test08_Length {

    public static void main(String[] args) {

        String str ="santvilas";
        System.out.println(str.length());

        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
    }
}
