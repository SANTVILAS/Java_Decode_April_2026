package module12_Recursion;

import java.util.Scanner;

public class Test05_Print_Number_Decresing_1_To_N {


    public static void print(int i,int n){

        if(i>n){
            return;
        }

        System.out.println(i);
        print(i+1,n);

    }

    static void main() {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        print(1,n);
    }
}
