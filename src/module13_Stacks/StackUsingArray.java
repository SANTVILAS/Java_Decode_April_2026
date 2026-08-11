package module13_Stacks;

public class StackUsingArray {


// yahan hum array ko access stack se kr rhe
//Aur storing element array me kar rhe

    //jo stack use kar rha h usse is baar se farq nhi padta elemrnt Array ya ll ki tah store hai
    int data[];
    private int top;


    public StackUsingArray() {
        //  this(10);
        //
        this.data = new int[10];// intilize array with capacity
        this.top = -1;


    }

    public StackUsingArray(int capacity) {
        this.data = new int[capacity];// intilize array with capacity
        this.top = -1;
    }


    public boolean isEmpty() {// this indivisual property of stacjUsinmg Array, har ek stack k loiye common kaise kar skte hai removed static
/*
        if(top==-1{
            return true;
        }else{
            return false;
        }*/

        return (top == -1);
    }

    public int size() {
        return top + 1; //no of element in stack
    }

    public int top() throws StackEmptyException {

        if (top == -1) {
            // throw new StackEmptyException("Stack is empty");

            StackEmptyException e = new StackEmptyException("Stack is empty");
            throw e;
        }
        return data[top];  //element get krna hai array se toh
    }

    public void push(int element) {

        /*if(top==data.length-1){
            throw new StackFullException("Stack is full");
        }*/

        if (top == data.length - 1) {

            doubleCapacity();
        }
        top++;
        data[top] = element;
    }

    private void doubleCapacity() {
        //yahan data array which is existing array usko temp var me lo then eke nya array banao double capacity ka
        //aur element copy karo
        int temp[] = data;
        data = new int[2 * temp.length];

        for (int i = 0; i < temp.length; i++) {

            data[i] = temp[i];
        }
    }


    public int pop() {

        if (top == -1) {
            throw new StackEmptyException("Stack is empty");
        }

        int popElement = data[top];
        top--;
        return popElement;
    }


    //we need to imlement 5 basic function


}


class StackUsingArrayMain {
    static void main() {

        StackUsingArray stack = new StackUsingArray(3);
        //yahan is class me naa array ka access milega naa hi top ka , play with stack functions


        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }

        while (!stack.isEmpty()) {
            try {
                System.out.println(stack.pop());
            } catch (StackEmptyException e) {
                //will never reach here
            }
        }
    }
}