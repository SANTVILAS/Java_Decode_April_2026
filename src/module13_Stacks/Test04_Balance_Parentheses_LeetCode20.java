package module13_Stacks;
import java.util.Stack;
public class Test04_Balance_Parentheses_LeetCode20 {

 /*   public static boolean isValid(String s) {

        char[] c = s.toCharArray();

        //here I took char[] , so value will be be char[i]=='('

        Stack<Character> stack = new Stack<>();

        for(int i=0;i<c.length;i++){


            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='['){


                stack.push(s.charAt(i));
            }else{

                if(stack.isEmpty()){
                    return false;
                }

                char top = stack.pop();

                if(c==')' && top!='('){
                    return false;
                }
                if(c=='}' && top!='{'){
                    return false;
                }
                if(c==']' && top!='['){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }*/


    public static boolean isValid(String s) {

        char[] c = s.toCharArray();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < c.length; i++) {

            // Opening bracket
            if (c[i] == '(' || c[i] == '{' || c[i] == '[') {

                stack.push(c[i]);

            } else {

                // Closing bracket but nothing to match
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if (c[i] == ')' && top != '(') {
                    return false;
                }

                if (c[i] == '}' && top != '{') {
                    return false;
                }

                if (c[i] == ']' && top != '[') {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }


    static void main() {
        String str = "()[]{}";
        boolean ans=isValid(str);
        System.out.println(ans);
    }
}
