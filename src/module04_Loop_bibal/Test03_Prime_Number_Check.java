package module04_Loop_bibal;



//Prime number check
public class Test03_Prime_Number_Check
{
    public static void main(String[] args) {
        int n=7;
        int i=2;



        boolean isPrime =true;
        if(n<2){
            System.out.println("Not A Prime");
            isPrime =false;

        }


        while(i<7){
            if(n%i==0){

                isPrime = false;
                break;

            }
            i++;
        }

        if(isPrime){
            System.out.println("Number is Prime");
        }else{
            System.out.println("Not A Prime");
        }
    }
}
