package module05_Pattern;

import java.util.Scanner;
/*
A
A B
A B C
A B C D
A B C D E
*/



public class Test06_Star_Triangle_ABC {
    public static void main(String[] args) {
        // jo ko utni bar chalo jistna i ki value hai

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) { //ye loop design decide krta hai ki kitne star print honge
                System.out.print((char) (j + 64) + " ");
            }
            System.out.println();
        }
    }
}