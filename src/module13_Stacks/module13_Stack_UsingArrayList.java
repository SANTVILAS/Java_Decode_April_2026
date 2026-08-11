package module13_Stacks;

import java.util.ArrayList;

public class module13_Stack_UsingArrayList{



       static ArrayList<Integer> list = new ArrayList<>();

        public static void push(int data){
            list.add(data);
        }

        public static int pop(){

            if(list.isEmpty()){
                throw new RuntimeException("Stack is empty");
            }
            return list.remove(list.size() - 1);
        }

        public static boolean isEmpty(){
            return list.isEmpty();

        }



        public static int peek(){

            if(list.isEmpty()){
                throw new RuntimeException("Stack is empty");
            }
            System.out.println("peek element is "+list.get(list.size()-1));
            return list.get(list.size()-1);

        }


    static void main() {


            push(10);
            push(20);
            push(30);
            peek();
        System.out.println(list);
            System.out.println(pop());
        System.out.println(list);// Output: 30
    }

}
