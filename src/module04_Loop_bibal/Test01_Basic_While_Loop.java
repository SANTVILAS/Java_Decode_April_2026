package module04_Loop_bibal;



public class Test01_Basic_While_Loop {

    public static void print1to10() {
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
    }

    public static void SumOfNumber1to10(){
        int sum = 0;
        int i = 1;
        while(i<10){
            sum = sum +i;
            i++;
        }
        System.out.println("\nSum of number from 1 to 10 is "+sum);
    }

    public static void countNumberOfDigit(){
        int num =1234567;
        int count =0;

        while(num>0){
           num= num/10;
              count++;
        }

        System.out.println("Number of digit "+count);
    }


    public static void main(String[] args) {
        print1to10();
        SumOfNumber1to10();
        countNumberOfDigit();
    }


}