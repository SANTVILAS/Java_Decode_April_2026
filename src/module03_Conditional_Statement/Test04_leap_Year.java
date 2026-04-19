package module03_Conditional_Statement;

import java.util.Scanner;

//Determine if a given year is a leap year. A year is a leap year if divisible by 4, but not 100 — unless also divisible by 400.


/*The else is necessary to ensure that exactly one of the two possible
messages is printed for any given input year. Without the else, if isLeapYear is false,
nothing would be printed for non-leap years, which would be incomplete
feedback for the user.*/

public class Test04_leap_Year {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int year=sc.nextInt();

        Boolean isLeapYear=false;


        if(year%4==0 && year%100!=0 || year%400==0){
            isLeapYear=true;
        }else{
            isLeapYear=false;
        }

    //    System.out.println(year+" is a leap year: "+isLeapYear); // this will be alaways printed regardless of the value of isLeapYear
        //that is why we need to use if-else statement to print the appropriate message based on the value of isLeapYear

         if(isLeapYear){
            System.out.println(year+" is a leap year");
        }else{
            System.out.println(year+" is not a leap year");
        }


    }
}
