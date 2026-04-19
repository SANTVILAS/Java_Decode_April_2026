package module02_String;

import java.util.Scanner;

public class Test15_Input_String_Builder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();

        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        System.out.println(sb);

        sb.setCharAt(1,'x');// StringBuilder me setCharAt method se
        // hum kisi bhi index pr character ko change kr skte hai

        System.out.println(sb);


    }
}
