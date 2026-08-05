package module12_Recursion;

import java.util.Scanner;

public class Test18_Generate_Paremtheses_Leetcode22 {


    public static void print(int open, int close, int n, String s){

        //base case
        if(s.length()==2*n){
            System.out.println(s);
            return;
        }

        if(open<n){
            print(open+1,close,n,s+"(");
        }

        if(open>close){
            print(open,close+1,n,s+")");
        }

    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(0,0,n,"");
    }
}
