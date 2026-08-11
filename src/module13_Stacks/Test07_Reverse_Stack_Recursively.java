package module13_Stacks;
import java.util.Stack;
public class Test07_Reverse_Stack_Recursively {




   /* But Wait... Is This Reversing the Stack?

    Your method:*/

/*    public static void RevSt_Rec(Stack stack){

        if(stack.isEmpty()){
            return;
        }

        int elem = stack.pop();

        System.out.println(elem);

        RevSt_Rec(stack);

        stack.push(elem);
    }*/

/*    does NOT actually reverse the stack.

    It only:

    Pops elements recursively.
    Prints them in reverse order.
    Pushes them back in the same order.

            So if original stack is:

    Top
 ↓
         30
         20
         10

    Output:

            30
            20
            10

    Wait—that's actually the normal pop order.

    If your intention is to reverse the stack, you need another operation/function to insert the popped element at the bottom of the stack.

    The key recursion concept

    Think about:

            stack.push(elem);

    as:

            "I temporarily removed this element before going deeper. Now that I'm coming back, I need to put it back."

    Without this line:

            stack.push(elem);

    your stack would be empty after the recursion finishes.

    So remember:

    Before recursion:
    POP → save element

    Go deeper:
    recursion

    After recursion:
    PUSH → restore element

    This is a very important recursion pattern:

    Whatever you remove/change before recursive call, you often restore after the recursive call.*/

public static void RevSt_Rec(Stack<Integer> stack){


    //base case
    if(stack.isEmpty()){
        return;
    }
    int elem = stack.pop();
    System.out.println(elem);
    RevSt_Rec(stack);

    stack.push(elem);



}


    static void main() {

        //initilize stack
        java.util.Stack<Integer> stack = new java.util.Stack<Integer>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println(stack);

        System.out.println("========================");
        RevSt_Rec(stack);

    }
}
