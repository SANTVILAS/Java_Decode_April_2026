package module10_Streams.section02_mislenous_question;

import java.util.Arrays;

public class Test02_Sum {

    static void main() {

        int arr[] = {1,3,5,7,8,9};
       int sum =Arrays.stream(arr).sum();
        System.out.println(sum);
    }
}
