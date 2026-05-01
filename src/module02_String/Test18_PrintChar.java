package module02_String;

import java.util.Scanner;

public class Test18_PrintChar {

    static void main() {
        Scanner sc = new Scanner(System.in);
        String str =sc.next();

        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }

    }
}
