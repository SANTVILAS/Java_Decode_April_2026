package module02_String;

public class Test05_Substring {

    public static void main(String[] args) {

        String str = "abcde";
        String subStr = str.substring(1, 4);
        System.out.println(subStr);

        String x="";
        System.out.println(x);
        System.out.println(x.length());

        String str1="abcde";

        String str2 = str1.substring(0, 3);
        System.out.println(str2);

       String str3=str1.substring(2,2);
        System.out.println(str3);

        System.out.println(str1.substring(2));



    }
}
