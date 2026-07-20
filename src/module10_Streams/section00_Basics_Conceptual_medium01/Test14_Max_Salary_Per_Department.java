package module10_Streams.section00_Basics_Conceptual_medium01;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Test14_Max_Salary_Per_Department {
    static void main() {

        record Emp(String dept, int salary) {}
        List<Emp> emps = List.of(new Emp("IT",10), new Emp("IT",50), new Emp("HR",30));

        Map<String, Optional<Emp>> top=emps.stream()
                .collect(Collectors.groupingBy(Emp::dept,Collectors.maxBy(Comparator.comparingInt(Emp::salary))));
        System.out.println(top);


    }
}
