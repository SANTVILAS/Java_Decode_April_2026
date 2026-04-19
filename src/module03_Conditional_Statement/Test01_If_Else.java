package module03_Conditional_Statement;


// Program to Check Whether a Character is Alphabet or Not:


import java.util.Scanner;

public class Test01_If_Else {

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
       char ch =sc.next().charAt(0);

       if((ch>'a') && (ch<'z') || (ch>='A') && (ch<='Z')){
           System.out.println("Charcter is Alphabet");
       }else{
           System.out.println("Character is not aphabet");
       }
       sc.close();

    }
}
