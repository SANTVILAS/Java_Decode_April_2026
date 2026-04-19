package module04_Loop_bibal;

public class Test02_Reverse_Number {

    public static int reverse(int n){
          int rev =0;

          while(n>0){
              int digit = n %10;
              rev = rev *10 + digit;
                n = n/10;
          }

        return rev;
    }


    public static void main(String[] args) {

        int n=123456;
        int ans=reverse(n);
        System.out.println(ans);
    }
}
