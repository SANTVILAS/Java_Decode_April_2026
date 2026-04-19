package module05_Pattern;

import java.util.Scanner;
/*

        *
        * *
        * * *
        * * * *
        * * * * *

        * * * * *
        * * * *
        * * *
        * *
        *
*/

public class Test08_Hrozontal_Flip_Triangle {

    public static void main(String[] args) {


            // jo ko utni bar chalo jistna i ki value hai

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) { //ye loop design decide krta hai ki kitne star print honge
                System.out.print("*" + " ");
            }
            System.out.println();
        }

        System.out.println();

        // jo ko utni bar chalo jistna i ki value hai

        for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n-i+1; j++) { //ye loop design decide krta hai ki kitne star print honge
                    System.out.print("*" + " ");
                }
                System.out.println();
            }
        }


}
