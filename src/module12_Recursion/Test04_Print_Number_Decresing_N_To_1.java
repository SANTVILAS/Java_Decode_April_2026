package module12_Recursion;

public class Test04_Print_Number_Decresing_N_To_1 {

    public static void print(int n){

  if(n==0){
      return;
  }


        System.out.println(n);
        print(n-1);
    }


    public static void main(String[] args) {

        int n=5;
        print(n);
    }
}
