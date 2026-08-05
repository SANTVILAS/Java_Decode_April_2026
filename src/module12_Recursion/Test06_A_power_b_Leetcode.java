package module12_Recursion;

import java.util.Scanner;

public class Test06_A_power_b_Leetcode {

    public static int power(int a, int b) {
        if (a == 0 && b == 0) {
            System.out.println("Not defined");
            return -1;
        }


        if (b == 0) {
            return 1;
        }
        return a * power(a, b - 1);
    }

    public static int power2(int a, int b) {
        if (a == 0 && b == 0) {
            System.out.println("Not defined");
            return -1;
        }
        if (b == 0) {
            return 1;
        }
        int ans = power2(a,b/2);
        if(b%2==0){
            return ans*ans;
        }
        else{
            return a*ans*ans;
        }
    }

    static void main() {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);
        int b = sc2.nextInt();

     //   System.out.println(power(a, b));

        System.out.println(power2(a, b));

    }
}
