package module04_Loop_bibal;

import java.util.Scanner;

public class Test07_AP {

    public static void main(String[] args) {

        //1,3,5,7,9
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1;i<2*n-1;i=i+2){
            System.out.print(i+" ");
        }
    }
}
