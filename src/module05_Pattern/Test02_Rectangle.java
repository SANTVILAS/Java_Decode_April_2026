package module05_Pattern;

import java.util.Scanner;

public class Test02_Rectangle {

    public static void main(String[] args) {

     /*   for(int i=1;i<=4;i++){  //control the number of rows
           for(int j=1;j<=8;j++){ //control the number of columns
               System.out.print("*");
           }
            System.out.println();

        }*/

        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();

        for(int i=1;i<=m;i++){  //control the number of rows
            for(int j=1;j<=n;j++){ //control the number of columns
                System.out.print("*");
            }
            System.out.println();

        }



    }
}
