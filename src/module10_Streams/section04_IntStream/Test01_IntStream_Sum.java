package module10_Streams.section04_IntStream;

import java.util.stream.IntStream;

public class Test01_IntStream_Sum {
    private static int sumOfNumberIntStream() {

       int ans =IntStream.rangeClosed(1,6).sum();

        return ans;
    }

    private static long countOfNumberIntStream() {

        long ans1 =IntStream.rangeClosed(1,6).count();

        return ans1;
    }

    public static void main(String[] args) {

            int result=sumOfNumberIntStream();
            System.out.println(result);

        long result1=countOfNumberIntStream();
        System.out.println(result1);





        }
}
