package module05_Pattern;

import java.util.Scanner;

public class Tets05_Star_Triangle {
    public static void main(String[] args) {
        // jo ko utni bar chalo jistna i ki value hai

        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();


        for(int i=1;i<=m;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
