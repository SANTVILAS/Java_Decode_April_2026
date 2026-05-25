package module10_Streams.section02_mislenous_question;

import java.util.List;

public class Test08_ShortCircuit_FindFirst_AnyMatch_Limit {


   /* limit(), findFirst(), anyMatch()?
    Short-circuiting operations allow a stream to stop
    processing early without evaluating all elements.
    These operations improve performance by avoiding unnecessary
    work. For example, findFirst() stops when it finds the first match, and anyMatch()
    stops as soon as a condition is true. These operations are crucial in large datasets where full
    traversal is expensive.
    */

    static void main() {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        int first = numbers.stream()
                .filter(n -> n > 20)
                .findFirst()
                .orElse(-1);

        boolean anyMatch = numbers.stream()
                .anyMatch(n -> n == 40);

        System.out.println(anyMatch);

    }
}
