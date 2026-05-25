package module10_Streams.section07_terminal_operation;

import java.util.List;

public class Test01_Reduce {


    //reduce(identity, accumulator)

    public static void main(String[] args) {

        List<Integer> list = List.of(1, 2, 3, 4, 5);

        int sum = list.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum);

        System.out.println();

        int mul = list.stream().reduce(1,(a,b)->a*b);
        System.out.println(mul);

        System.out.println();


        int max = list.stream().reduce(Integer.MIN_VALUE,(a,b)->a>b?a:b);
        System.out.println(max);

    }

}
