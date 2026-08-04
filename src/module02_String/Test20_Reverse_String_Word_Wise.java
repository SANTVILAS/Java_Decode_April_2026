package module02_String;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test20_Reverse_String_Word_Wise {

    public static void reverseWord(String str){

        char[] ch=str.toCharArray();

        //Here we have to use ch[], dont usr str.chatAt(i4)

        for(int i=ch.length-1;i>=0;i--){
           // System.out.print(str.charAt(i));


            System.out.print(ch[i]);
        }


    }

    public static void reverseString_Using_Java8(String str){

        List<String> words= Arrays.asList(str.split(" "));


        Collections.reverse(words);

        words.forEach(System.out::print);

    }





        public static void main(String[] args) {

            String str = "I am santvilas keshari";
        //o/p==>I ma salivtnas irahsek
            String[] words = str.split(" ");

            for(String word : words){

                for(int i = word.length()-1; i>=0; i--){

                    System.out.print(word.charAt(i));
                }

                System.out.print(" ");
            }
        }



}
