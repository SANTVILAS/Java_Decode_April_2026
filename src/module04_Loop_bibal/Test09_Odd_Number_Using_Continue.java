package module04_Loop_bibal;

public class Test09_Odd_Number_Using_Continue
{

    public static void main(String[] args) {

        for(int i=0;i<100;i++){
           if(i%2==0){
               continue;
           }
            System.out.println(i);
        }
    }

}
