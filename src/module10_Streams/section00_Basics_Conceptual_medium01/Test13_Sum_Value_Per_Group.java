package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.List;
import java.util.stream.Collectors;

public class Test13_Sum_Value_Per_Group {


    static void main() {

        record Emp(String dept, int salary) {}
        List<Emp> emps = List.of(new Emp("IT",10), new Emp("IT",20), new Emp("HR",5));

        java.util.Map<String,Integer> sumByDept =emps.stream()

                .collect(Collectors.groupingBy(Emp::dept,Collectors.summingInt(Emp::salary)));

        System.out.println(sumByDept);

       /* Step 1: Read the Question

        Find the total salary department-wise.

                Break it into two parts:

        Department-wise → Group by department
        Total salary → Sum salary

        Immediately think:

        Group
                +
                Sum
        Step 2: Convert English to Streams

        Question says:

        Department-wise

↓

        groupingBy(Emp::dept)

        Question says:

        Sum salary

↓

        summingInt(Emp::salary)

        Now combine them.

                Collectors.groupingBy(
                        Emp::dept,
                        Collectors.summingInt(Emp::salary)
                )

        That's it.
*/



    }
}
