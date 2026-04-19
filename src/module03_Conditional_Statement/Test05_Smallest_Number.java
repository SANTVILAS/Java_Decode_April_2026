package module03_Conditional_Statement;

public class Test05_Smallest_Number {

    public static void main(String[] args) {


        int a =20;
        int b=20;
        int c =20;

        if(b<a && b<c){
            System.out.println("Smallest number is 1"+b);
        }else{
            if(a<b && a<c){
                System.out.println("Smallest number is 2"+a);

            }else{
                System.out.println("Smallest number is 3 "+c);
            }
        }

    }
}
