package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;

public class Test05_Third_Smallest_Number {
    static void main() {


        int[] array = {4, 2, 7, 1, 5, 3, 6};
        int k=3;


        int ans=Arrays.stream(array)
                .sorted()
                .skip(k-1)
                .findFirst()
                .orElse(0);

        System.out.println(ans);
    }
}
