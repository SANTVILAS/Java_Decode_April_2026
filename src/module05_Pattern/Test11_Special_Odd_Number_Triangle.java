package module05_Pattern;

import java.util.Scanner;

public class Test11_Special_Odd_Number_Triangle {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        //method 1

       /* for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) { //ye loop design decide krta hai ki kitne star print honge
                System.out.print(2*j-1+" ");
            }
            System.out.println();
        }*/

        //method 2
        //ye code bhi same output dega but isme humne ek variable a banaya hai jisme hum odd number store kr rahe hai aur usko print kr rahe hai
        System.out.println();

        for (int i = 1; i <= n; i++) {
            int a=1;
            for (int j = 1; j <= i; j++) { //ye loop design decide krta hai ki kitne star print honge
                System.out.print(a+" ");
                a=a+2;
            }
            System.out.println();
        }


    }
}
