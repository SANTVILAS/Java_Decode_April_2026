package module10_Streams.practice04_medium_blog04;

import java.util.*;

public class Test01_Second_Highest_Salary {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
               /* new Employee(1, "John Smith", "IT", 75000.0),
                new Employee(2, "Sarah Johnson", "HR", 65000.0),
                new Employee(3, "John Smith", "Marketing", 70000.0),
                new Employee(4, "Mike Wilson", "IT", 80000.0),
                new Employee(5, "Sarah Johnson", "Finance", 90000.0),
                new Employee(6, "Emily Brown", "HR", 62000.0)*/
        );

        //  Sort Descending ==>ReverseIt==>Skip(1)==>findFirst==>OptionalCatch
        Optional<Employee> secondHighest = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1)
                .findFirst();

        secondHighest.ifPresent(System.out::println);

        System.out.println("==============================================");

        //using map if you want distinct salary
  //  careful using Sorted(Comparator.reverseOrder)
        Optional<Double> secondHighestSalary = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

     //   System.out.println(secondHighestSalary.orElse(null));

        System.out.println(secondHighestSalary);// it will return Optional.empty


        System.out.println("===========================================");


      /*  .mapToDouble(Employee::getSalary)

        Produces an IntStream's cousin, a DoubleStream.

        Visualization*/

     /*   DoubleStream

        50000.0
        70000.0
        60000.0

        Still a

        DoubleStream*/

/*
        .boxed()

        This converts every primitive double into a Double object.*/


        OptionalDouble secondHighestOptinal = employees.stream()
                .mapToDouble(Employee::getSalary)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .mapToDouble(Double::doubleValue)
                .findFirst();

       if (secondHighestOptinal.isPresent()){
           System.out.println(secondHighestOptinal.getAsDouble());

       }else {
           System.out.println("Second Highest Salary not found");
       }



       //// Get employees older than 30 and sort by salary descending

        

    }
}