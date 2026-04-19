package module05_Pattern;

import java.util.Scanner;

public class Test12_Flied_Trianle122345678910 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a=1; // a dono loop k bahar intitialize krene ,a is used to print the number in the pattern and it is incremented after every print
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) { //ye loop design decide krta hai ki kitne star print honge
                System.out.print(a + " ");
                a++;
            }
            System.out.println();
        }
    }
}
