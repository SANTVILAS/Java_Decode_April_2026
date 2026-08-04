package module12_Recursion;

public class Test12_Remove_X_From_String {

    public static String removeX(String str) {

        // Base case
        if(str.length()==0){
            return "";
        }

        //pahle step hum krenge aur baad ka step recusrion ko bolenge krne ko
        String ans ="";
        if(str.charAt(0)!='x'){
         ans = ans + str.charAt(0);
        }

        //
        String smallAns=removeX(str.substring(1));
        return ans + smallAns;


    }

    static void main() {

        String str = "xbxa";
        System.out.println(removeX(str));
    }
}
