package module04_Loop_bibal;

import java.util.Scanner;

public class Test08_Break_Composite_Number {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();


        int x=0;

        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                System.out.println("n is composite number");
                x=1; //is composite number
                break;
            }
        }
        if(n==1){
            System.out.println("Neither prime nor composite");
        } else if(x==0){
            System.out.println("prime number");
        }else{
            System.out.println("Default");
        }


    }
}
