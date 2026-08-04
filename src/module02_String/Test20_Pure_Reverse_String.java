package module02_String;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test20_Pure_Reverse_String {


    //Using String Builder
    public static void revserseStringUsingStringBuffer_ReverseMethod(){

        StringBuffer sb =new StringBuffer("Learn java");
        sb.reverse();

        System.out.println(sb.toString());
    }

    //Using CharAt() method

    public static void reverseWord_UsingCharAt(String str){

        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
        System.out.println(); // Add a new line after printing the reversed string
    }


   //Using toCharArray()

    public static void reverseWord_Using_toCharArray(String str){

        char[] ch = str.toCharArray();

        int left =0;
        int right =ch.length-1;

       while(left<right){


           char temp = ch[left];
           ch[left] = ch[right];
           ch[right] = temp;

           left++;
           right--;
        }

        System.out.println(new String(ch));
    }



    public static void ReverseWithoutBuiltin(){

        System.out.println("======================");
       String str = "I am Santvilas Keshari!";
       String reverse = "";

       for(int i = str.length() - 1; i >= 0; i--){
           reverse += str.charAt(i);
       }

       System.out.println(reverse);
    }


    public static void ReverseEfficient(String str){


        StringBuilder sb = new StringBuilder();

        for(int i=str.length()-1; i>=0; i--){
            sb.append(str.charAt(i));
        }

        System.out.println(sb.toString());
    }

    public static void main(String[] args) {

        revserseStringUsingStringBuffer_ReverseMethod();
        String str ="I am Santvilas Keshari!";
        reverseWord_UsingCharAt(str);
        reverseWord_Using_toCharArray(str);
       // reverseString_Using_Java8(str);
        ReverseWithoutBuiltin();
        System.out.println("=================");
        ReverseEfficient(str);
    }
}

