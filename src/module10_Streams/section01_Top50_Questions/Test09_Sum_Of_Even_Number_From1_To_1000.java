package module10_Streams.section01_Top50_Questions;

import java.util.stream.IntStream;

/*That naturally breaks into 3 thoughts:

Generate numbers from 1 to 1000
Keep only even numbers
Add them all*/


public class Test09_Sum_Of_Even_Number_From1_To_1000 {

    static void main() {

        int sumOfNumber=IntStream.rangeClosed(1,1000).filter(i->i%2==0).sum();
        System.out.println(sumOfNumber);
    }
}
