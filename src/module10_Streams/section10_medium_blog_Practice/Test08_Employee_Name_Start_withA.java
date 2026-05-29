package module10_Streams.section10_medium_blog_Practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private int age;
    private String department;

    // Constructor
    public Employee(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + ", department='" + department + "'}";
    }
}

public class Test08_Employee_Name_Start_withA {

    public static void main(String[] args) {

        // List of employees
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 25, "IT"),
                new Employee("Bob", 30, "HR"),
                new Employee("Andrew", 28, "Finance"),
                new Employee("John", 35, "IT"),
                new Employee("Anna", 24, "Marketing")
        );

        List<Employee> list=employees.stream().filter(emp->emp.getName().startsWith("A")).collect(Collectors.toList());


        list.forEach(System.out::println);

    }
}