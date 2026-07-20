package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Comparator;
import java.util.List;

public class Test16_Sort_Object_By_Fields {

    static void main() {

        record Emp(String name, int age) {}
        List<Emp> emps = List.of(new Emp("B",20), new Emp("A",20), new Emp("C",10));

        java.util.List<Emp> sortedBasisOfName =emps.stream()


                .sorted(Comparator.comparing(Emp::name)).toList();

        System.out.println(sortedBasisOfName);

        System.out.println("======================================");

        java.util.List<Emp> sortedBasisOfAge =emps.stream()


                .sorted(Comparator.comparingInt(Emp::age)).toList();

        System.out.println(sortedBasisOfAge);


        // How to multi-sort (age then name)?


        System.out.println("======================================");

        List<Emp> sorted=emps.stream()
                .sorted(Comparator.comparing(Emp::name).thenComparing(Comparator.comparingInt(Emp::age))).toList();


        System.out.println(sorted);
    }
}
