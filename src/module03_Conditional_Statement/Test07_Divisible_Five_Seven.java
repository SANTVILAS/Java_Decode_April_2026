package module03_Conditional_Statement;


//Write a program to check whether a number is divisible by 5 and 11 or not
public class Test07_Divisible_Five_Seven {

    public static void main(String[] args) {

        int num =35;

   //yahan par multiple condition check karne ke liye hum multiple if statement use karenge
        if(num % 5==0 && num % 7==0){
            System.out.println(num+" is divisible by 5 and 11");
        }if(num%5==0){
            System.out.println(num+" is divisible by 5");
        }if(num %7==0){
            System.out.println(num+" is divisible by 7");
        }else{
            System.out.println(num+" is not divisible by 5 and 7");
        }


        System.out.println("Using else if");

        //yahan par sirf ek hi condition true hogi

        if(num%5==0){
            System.out.println(num+" is divisible by 5");
        }else if(num % 5==0 && num % 7==0){
            System.out.println(num+" is divisible by 5");
        }else if(num %7==0){
            System.out.println(num+" is divisible by 7");
        }else{
            System.out.println(num+" is not divisible by 5 and 7");
        }
    }
}
