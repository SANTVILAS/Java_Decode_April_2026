package module13_Stacks;


//This can be done by sliding window pattern
import java.util.Stack;

public class Test08_Remove_Consecutive_Duplicates_From_String_GFG {

    static String removeDuplicates(String str) {

        Stack<Character> stack = new Stack<>();

        StringBuilder result = new StringBuilder();


        for(Character c:str.toCharArray()){

            if(stack.isEmpty() || stack.peek() != c){
                stack.push(c);
            }
        }

        while(!stack.isEmpty()){
            result.append(stack.pop());
        }

        result.reverse().toString();


        return result.toString();
    }



    static void main() {

        String str = "aaaabbbbb";
        String ans=removeDuplicates(str);
        System.out.println(ans);
    }
}
