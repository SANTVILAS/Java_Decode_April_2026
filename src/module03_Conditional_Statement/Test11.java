package module03_Conditional_Statement;
//Write a Java program that reads an positive integer and count the number of digits
public class Test11 {
    public static void main(String[] args) {
        int n=0;
        if(n<=0){
            System.out.println("Please enter a positive integer");
            return;

        }
        if (n == 0) {
            System.out.println("Number of digits: 1");
        }



        int count=0;
        while(n>0){
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
