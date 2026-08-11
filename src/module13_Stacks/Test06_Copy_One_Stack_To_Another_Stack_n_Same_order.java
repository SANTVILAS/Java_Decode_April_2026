package module13_Stacks;

import java.util.Stack;

public class Test06_Copy_One_Stack_To_Another_Stack_n_Same_order {

    static void main() {


        java.util.Stack<Integer> stack = new java.util.Stack<Integer>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println(stack);

        java.util.Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()) {

            tempStack.push(stack.pop());
        }

        Stack<Integer> st_final = new Stack<>();

        while(!tempStack.isEmpty()){
             st_final.push(tempStack.pop());
        }

        System.out.println(st_final);
    }
}
