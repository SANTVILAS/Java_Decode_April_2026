package module12_Recursion;

public class Test03_Fibonacci_Number {


    //I need to find nth fib number
    public static int fib(int n){

   if(n==0 || n==1){
       return n;

   }

        return fib(n-1) + fib(n-2);


    }

    public static void main(String[] args) {
       int n=3;
       int ans = fib(n);
        System.out.println(ans);

    }
}
