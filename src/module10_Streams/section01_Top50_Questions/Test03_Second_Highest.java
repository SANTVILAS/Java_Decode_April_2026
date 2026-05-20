package module10_Streams.section01_Top50_Questions;

import java.util.Arrays;
import java.util.Comparator;




public class Test03_Second_Highest {

    public static int secondHighestNumber(int arr[]) {

        int ans = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        return ans;
    }

public static int secondLargest(int arr[]){

        int largest = Integer.MIN_VALUE;
        int secondLarget =Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){

            if(arr[i]>secondLarget){
                secondLarget= largest;
                   largest = arr[i];

            }if(arr[i]<secondLarget && arr[i]>largest){
                secondLarget =arr[i];
            }
        }
        return secondLarget;
}




    public static void main() {
        int arr[] = {2,5,9,3,1};

        int secondHighestNumber=Test03_Second_Highest.secondHighestNumber(arr);
        System.out.println(secondHighestNumber);
        System.out.println("=============================================");

        int secondLargest=Test03_Second_Highest.secondLargest(arr);
        System.out.println(secondLargest);

    }
}
