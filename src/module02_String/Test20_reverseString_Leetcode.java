package module02_String;



public class Test20_reverseString_Leetcode {

    public static char[] reverseChar(char[] c){

        int count=0;
        char[] arr = new char[c.length];

        for(int i=c.length-1;i>=0;i--){  //>= must hai aur length -1 lenamat bhoolo
            arr[count] = c[i];
            count++;
        }
       return arr;
    }

    static void main() {

        char[] s = {'H','e','l','l','o'};
        char[] ans=reverseChar(s);

        for(Character c:ans) {
            System.out.print(c+" ");
        }
    }
}
