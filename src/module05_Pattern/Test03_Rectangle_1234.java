package module05_Pattern;

import java.util.Scanner;

public class Test03_Rectangle_1234 {



           /* 1 2 3 4 5
            1 2 3 4 5
            1 2 3 4 5
            1 2 3 4 5*/


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                System.out.print(j+" ");// place i here then we will get 1 1 1 1 1
            }
            System.out.println();
        }
    }
}
