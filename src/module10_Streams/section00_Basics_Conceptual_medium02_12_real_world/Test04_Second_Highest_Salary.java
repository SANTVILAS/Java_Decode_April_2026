package module10_Streams.section00_Basics_Conceptual_medium02_12_real_world;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test04_Second_Highest_Salary {

    static void main() {

        List<Employee> employees = List.of(
                new Employee("John", "IT", "Male", 75000, 28),
                new Employee("Alice", "HR", "Female", 65000, 30),
                new Employee("Bob", "IT", "Male", 82000, 35),
                new Employee("Emma", "Finance", "Female", 90000, 40),
                new Employee("David", "IT", "Male", 70000, 26),
                new Employee("Sophia", "HR", "Female", 68000, 29)
        );

       Optional<Employee> ans = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .skip(1)
                .findFirst();

        System.out.println(ans);

    }
}
