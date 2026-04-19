package module05_Pattern;

import java.util.Scanner;

     /*   1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5*/


public class Test06_Star_Triangle_123 {
    public static void main(String[] args) {
        // jo ko utni bar chalo jistna i ki value hai

        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();


        for(int i=1;i<=m;i++){
            for(int j=1;j<=i;j++){ //ye loop design decide krta hai ki kitne star print honge
                System.out.print(j+" ");
            }
            System.out.println();
        }




    }

}
