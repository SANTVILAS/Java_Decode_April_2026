package module05_Pattern;

import java.util.Scanner;

public class Test07_Mixture_Triangle_ABC_123 {




    public static void main(String[] args) {
        // jo ko utni bar chalo jistna i ki value hai

        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();


        for (int i = 1; i <= m; i++) {

        if(i%2!=0){
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }else{
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + j - 1));
            }
            System.out.println();
        }
        }
    }
}
