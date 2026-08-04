package module12_Recursion;

import java.util.Scanner;

public class Test02_Sum_another_method {

    public static void sum(int n, int sum){


        if(n==0){
            System.out.println(sum);
            return;
        }

        sum(n-1, sum+n);//here call and work we are doing
    }

    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

         sum(n,0);
    }
}
