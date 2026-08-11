package module13_Stacks;

import java.util.Stack;


public class Test05_Reverse_Stack {

    static void main() {

        Stack<Integer> stack = new Stack<Integer>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println(stack);

        Stack<Integer> newStack = new Stack<>();
        while (!stack.isEmpty()) {

            newStack.push(stack.pop());
        }

        System.out.println(newStack);

    }
}
