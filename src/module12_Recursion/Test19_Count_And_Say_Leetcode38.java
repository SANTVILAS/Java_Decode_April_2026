package module12_Recursion;

public class Test19_Count_And_Say_Leetcode38 {


    //Hint compress string


    public static String countAndSay(int n){

        if(n==1){
            return "1";
        }//base case

        String s=countAndSay(n-1);
        //now we have to modify s

        String ans= "";

        int i=0,j=0;

        while(j<s.length()){

            if(s.charAt(i)==s.charAt(j)){
                j++;
            }else{
                int len = j-i;
                ans = ans+ len;
                ans = ans+ s.charAt(i);
                i=j;
            }
        }
        int len = j-i;
        ans = ans+ len;
        ans = ans+ s.charAt(i);
        i=j;
        return ans;
    }
    static void main() {

       String ans= countAndSay(4);
        System.out.println(ans);


    }
}
