package module13_Stacks;

import javax.imageio.stream.ImageInputStream;


class Stack{

    private  int[] arr;
    private  int top;

    public Stack(int size){

        this.top = -1;
        this.arr =new int[size];
    }


    public void push(int data){
       if(top==arr.length-1){
           throw new RuntimeException("Stack is full");
       }

        top++;//ye line pahle ayegi very imp line
        //agr ye line aphle nhi hue toh arr[-1] pe value push krnme ki koshsis hogi
        //jisse array index out of bound exceptionayega


        arr[top] = data;

    }


    public int pop(){

        if(top==-1){
          /*  System.out.println("Stack is empty");
            return -1;*/

            throw new RuntimeException("Stack is empty");
        }
        int data= arr[top];
        top--;
        return data;
    }

    public boolean isEmpty(){

        if(top==-1){
            return true;
        }
        return false;
    }

    public int peek(){

        if(top==-1){
            throw new RuntimeException("Stack is empty");
        }
        return arr[top];
    }



}


class Test02_Stack_Using_Array {


    public static void main(String[] args) {


            Stack stack = new Stack(5);
            stack.push(10);
            stack.push(20);


            stack.peek();

            stack.pop();

            stack.isEmpty();

        System.out.println(stack.peek());

    }
}
