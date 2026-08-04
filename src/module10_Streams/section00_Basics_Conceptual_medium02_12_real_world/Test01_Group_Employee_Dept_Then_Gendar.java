package module10_Streams.section00_Basics_Conceptual_medium02_12_real_world;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


//// Group employees by department and then by gender
///
///


public class Test01_Group_Employee_Dept_Then_Gendar {

    public static void main(String[] args) {




        List<Employee> employees = List.of(
                new Employee("John", "IT", "Male", 75000, 28),
                new Employee("Alice", "HR", "Female", 65000, 30),
                new Employee("Bob", "IT", "Male", 82000, 35),
                new Employee("Emma", "Finance", "Female", 90000, 40),
                new Employee("David", "IT", "Male", 70000, 26),
                new Employee("Sophia", "HR", "Female", 68000, 29)
        );

        Map<String, Map<String, List<Employee>>> grouped =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::department,
                                Collectors.groupingBy(Employee::gender)
                        ));

     //   System.out.println(grouped);



        //// Calculate average salary by department and gender

        Map<String, Map<String, Double>> avgSalaryByDeptGender = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.groupingBy(
                                Employee::gender,
                                Collectors.averagingDouble(Employee::salary)
                        )
                ));

        System.out.println(avgSalaryByDeptGender);
    }
}