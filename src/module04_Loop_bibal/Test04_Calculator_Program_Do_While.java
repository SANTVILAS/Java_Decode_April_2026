package module04_Loop_bibal;

import java.util.Scanner;

//Implement a simple calculator menu using a do-while loop that keeps running until the user chooses to exit.
public class Test04_Calculator_Program_Do_While {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("Enter you choice ");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            choice = sc.nextInt();



            int a =sc.nextInt();
            int b =sc.nextInt();

            if(choice>1 && choice<5){
                switch (choice) {
                    case 1:
                        System.out.println("Addition: "+(a+b));
                        break;
                    case 2:
                        System.out.println("Subtraction: "+(a-b));
                        break;
                    case 3:
                        System.out.println("Multiplication: "+(a*b));
                        break;
                    case 4:
                        if(b!=0){
                            System.out.println("Division: "+(a/b));
                        }else{
                            System.out.println("Cannot divide by zero");
                        }
                        break;
                    default:
                        System.out.println("Invalid choice");
                }

            }else if(choice==5){
                System.out.println("Exiting the program...");
                break;
            }else {
                System.out.println("Invalid choice");
            }
        }while(choice!=5);
     sc.close();

    }

}
