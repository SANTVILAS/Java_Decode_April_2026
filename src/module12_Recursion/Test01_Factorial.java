package module12_Recursion;

public class Test01_Factorial {


    public static int factorial(int n){

        if(n==0 || n==1){
            return 1;
        }

        int smallerProbem = factorial(n-1);
        return n * smallerProbem;
    }

    public static void main(String[] args) {

        System.out.println(factorial(5));
    }
}
