package module02_String;

import java.util.Scanner;

public class Test02_Find_Number_Vowel {

    public static int countVowel(String str){
        int count =0;

        for(int i=0;i<str.length();i++){

            char ch = str.charAt(i);

            if(isVowel(ch)){
                count++;

            }
        }

      return count;
    }

    public static boolean isVowel(char ch){

        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
        return true;
        }
        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine();
        int ans=countVowel(str);
        System.out.println(ans);
    }
}
