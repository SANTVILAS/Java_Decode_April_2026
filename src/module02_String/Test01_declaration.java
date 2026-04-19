package module02_String;

import java.util.Scanner;

public class Test01_declaration {

    public static void main(String[] args) {

        String str = "Hello World";
        System.out.println(str);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.next();
        System.out.println("Your name is " + name);

        sc.nextLine();

        System.out.println("Enter your full name");
        String fullName =sc.nextLine();
        System.out.println("My fulkl name is "+fullName);
    }
}
