package module12_Recursion;

import java.lang.classfile.attribute.ModuleAttribute;
import java.util.Scanner;

public class Test17_HCF {


    public  static int printHCF(int a,int b){  //TC min(a,b)

        for(int i = Math.min(a, b); i >= 1; i--){
            if(a % i == 0 && b % i == 0){
                return i;
            }
        }
        return 1;
    }

    static void main() {

        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(printHCF(a, b));


    }
}
