package module02_String;

import java.sql.SQLOutput;

public class Test03_Index_Of_And_CampreTo {

    public static void main(String[] args) {

        String str1 = "Hello World";
        String str2 = "Hello World";

        System.out.println(str1.indexOf("o"));
        System.out.println(str1.indexOf('s'));

        //use compareTo to compare two strings lexographycally


        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo("Hello World!"));
        System.out.println(str1.compareTo("Hello Worl"));

        String a = "abc";
        String b="abcggg";
        System.out.println(a.compareTo(b));

        System.out.println(str1.contains("World"));
        System.out.println(str1.contains("world"));

        System.out.println(a.startsWith("ab"));
        System.out.println(a.endsWith("c"));



    }
}
