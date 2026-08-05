package module12_Recursion;

public class Test16_All_Permutations_abc {

    static void printPermutations(String ans, String str) {



        if(str.length() == 0){
            System.out.println(ans);
            return;
        }
        //jitni leenth h utni ar call lagega

        for(int i=0;i< str.length();i++){

            char ch= str.charAt(i);
            String left = str.substring(0,i);
            String right = str.substring(i+1);

            printPermutations(ans+ch,left+right);

        }
    }

    static void main() {

        String str = "abc";
        printPermutations("",str);

    }
}
