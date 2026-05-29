import java.util.Arrays;
import java.util.List;

//Check if a list of integers contains a prime number using Java streams:

public class Test03_Prime_Checker {


    public static boolean isPrime(int number) {
         if(number<1){
             return false;
         }


         for(int i=2;i<Math.sqrt(number);i++){

             if(number%i==0){
                 return false;
             }
         }
         return true;
    }


}



public static void main(String[] args) {
    List<Integer> listOfInteger=Arrays.asList(3,5,6,7,8,9,1,11,23,56,7,8);

/*    boolean isPriem=listOfInteger.stream()
            .anyMatch(Test03_Prime_Checker::isPrime);*/

    boolean isPrime = listOfInteger.stream().anyMatch(num-> Test03_Prime_Checker.isPrime(num));

    System.out.println(isPrime);
}