package module03_Conditional_Statement;

import java.util.Scanner;

//Write a program to input marks of five subjects Physics, Chemistry, Biology, Mathematics and Computer. Calculate percentage and grade according to following:
//Write a program to input marks of five subjects Physics, Chemistry, Biology, Mathematics and Computer. Calculate percentage and grade according to following:
public class Test10_Calculate_Percentage {

    public static void main(String[] args) {
     /*   Percentage >= 90% : Grade A
        Percentage >= 80% : Grade B
        Percentage >= 70% : Grade C
        Percentage >= 60% : Grade D
        Percentage >= 40% : Grade E
        Percentage < 40% : Grade F*/

        Scanner sc = new Scanner(System.in);
        int phy=sc.nextInt();
       int che= sc.nextInt();
        int bio=sc.nextInt();
        int mat=sc.nextInt();
       int com= sc.nextInt();

        int total=phy+che+bio+mat+com;
        double percentage=(total/500.0)*100;

        if(percentage>=90){
            System.out.println("Grade A");
        }else if(percentage>=80){
            System.out.println("Grade B");
        }else if(percentage>=70){
            System.out.println("Grade C");
        }else if(percentage>=60){
            System.out.println("Grade D");
        }else if(percentage>=40){
            System.out.println("Grade E");
        }else{
            System.out.println("Grade F");
        }





    }
}
