package module10_Streams.practice_blog05;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test07_Second_Highest_Salary {

    static void main() {

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 70000),
                new Employee("Bob", 80000),
                new Employee("Charlie", 60000),
                new Employee("David", 90000),
                new Employee("Eve", 80000)
        );


        java.util.Optional<Employee> secondHighestSal =employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .distinct()
                .skip(1)
                .findFirst();

        System.out.println(secondHighestSal);


    }
}
