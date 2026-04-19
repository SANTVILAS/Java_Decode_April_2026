package module03_Conditional_Statement;


import java.util.Scanner;

//Write a program to input any character and check whether it is alphabet, digit or special character
public class Test08_Check_digit_Alpha_Special {

    //That is good question to check your basic knowledge of character and ASCII value
    //Here I can see diffece between if and else if

    public static void main(String[] args) {


        //kisi bhi word ka pahla letter char hi hota hai


        Scanner sc = new Scanner(System.in);
         char ch=sc.next().charAt(0);


        /* if((ch>='a') && (ch<='z') || (ch>='A') && (ch<='Z')){
             System.out.println("Alphabet");
         }if(ch>='0' && ch<='9'){
             System.out.println("Digit");
         }else{
             System.out.println("Special Character");

        }*/

        if((ch>='a') && (ch<='z') || (ch>='A') && (ch<='Z')){
            System.out.println("Alphabet");
        }else if(ch>='0' && ch<='9'){
            System.out.println("Digit");
        }else{
            System.out.println("Special Character");

        }

    }
}
