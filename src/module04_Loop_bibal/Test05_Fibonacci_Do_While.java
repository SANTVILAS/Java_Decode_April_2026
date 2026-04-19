package module04_Loop_bibal;

public class Test05_Fibonacci_Do_While {


        public static void main(String[] args) {

        int a =0;
        int b=1;
        int count =0;
        int c;
            System.out.print(a+" "+b+" ");
        do{

            c = a+b;
                System.out.print(c+" ");
            a=b;
            b= c;
            count++;
        }while(count <20);
    }
}
