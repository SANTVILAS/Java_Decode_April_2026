package module13_Stacks;

//generic LL
class Node<T>{
    T data;
    Node<T> next;

    public Node(T data) {
        this.data = data;
        this.next = null;

    }

}


public class StackUsingLL<T> {

   private Node<T> head;
    private int size;// that is size of Stack


    public StackUsingLL(){
        head=null;// defualt value null honi chahiye
        size=0;   //default value 0 hona chahiye
    }

    int size(){
      return size;
    }

    T top(){
      if(isEmpty()){
          throw new RuntimeException("Stack is empty");
      }
      return head.data;
    }

    boolean isEmpty(){
        if(head==null){
            return true;
        }
        return false;
    }

    public void push(T element){

        //ek node insert krna hai Stack me
        // toh node banp
        Node<T> newNode= new Node<>(element);
        newNode.next=head;  // newNode k next me head
        head=newNode; // aur head ko newNode bna do
        size++;

    }

    T pop(){

        T tempData = head.data;
        head = head.next;
        return tempData;
    }

}


class StackUsingLLMain {


    static void main() {

        StackUsingLL<Integer> stack = new StackUsingLL<>();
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