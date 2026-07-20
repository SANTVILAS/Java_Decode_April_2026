package module10_Streams.practice02_medium_02;

import java.util.*;
import java.util.stream.Collectors;

public class Test01_Count_Male_Female_Employee {


    public static void main() {
        List<Employee> employeeList = new ArrayList<Employee>();

        employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));


        // no of male and female employee method 1

        Map<String, Long> noOfMaleAndFemaleEmployees = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));

        System.out.println(noOfMaleAndFemaleEmployees);


        // no of male and female employee method 2

        Map<Boolean, Long> result = employeeList.stream()
                .collect(Collectors.groupingBy(
                        emp -> "Male".equalsIgnoreCase(emp.getGender()),
                        Collectors.counting()));

        System.out.println(result);


        System.out.println("=========================print all Department in organisation========================");
        //Customize Toolbar…
        //print all Department in organisation
        List<String> departments = employeeList.stream()
                .map(Employee::getDepartment)
                .distinct()
                .collect(Collectors.toList());

        System.out.println(departments);


        System.out.println("=========Count By Department================");

        Map<String, Long> countByDept = employeeList.stream()
                .collect(Collectors.groupingBy
                        (Employee::getDepartment,
                                Collectors.counting()));


        for (Map.Entry<String, Long> entry : countByDept.entrySet()) {

            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        System.out.println("========================");
        employeeList.stream()
                .filter(emp->emp.getYearOfJoining()>2015).map(Employee::getName).forEach(System.out::println);

        System.out.println("===============================");

        DoubleSummaryStatistics emp=employeeList.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));


        System.out.println(emp.getAverage());
        System.out.println(emp.getSum());

        System.out.println("===========Get Max Age================");

       java.util.Optional<Employee> oldestEmployee =employeeList.stream()
                .max(Comparator.comparingInt(Employee::getAge));

     //   System.out.println(oldestEmployee);

      Employee emp1 = oldestEmployee.get();  //can give java.util.NoSuchElementException
      System.out.println(emp1);

        System.out.println(emp1.getId());
        System.out.println(emp1.getName());

        //or

        employeeList.stream()
                .max(Comparator.comparingInt(Employee::getAge))
                .ifPresent(empt -> {
                    System.out.println("Name: " + empt.getName());
                    System.out.println("Age: " + empt.getAge());
                    System.out.println("Department: " + empt.getDepartment());
                });

//group emp by department

        System.out.println("==============group emp by department======================");

        Map<String, List<Employee>> employeesByDesignation =
                employeeList.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));

        employeesByDesignation.forEach((designation, employees) -> {
            System.out.println(designation + " -> " + employees);
        });

    }
}
