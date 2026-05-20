package module11_java8.section04_Interview_Questions.Test02_Bank_Of_America;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Employee1 {

    private String name;
    private int age;
    private double salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
    }

    public Employee1(String name, int age, double salary) {
        super();
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

}

public class Test04_Sort_Employee {
    static void main() {

        List<Employee1> list = Arrays.asList(
                new Employee1("vilas", 25, 1000),
                new Employee1("sant", 24, 2000),
                new Employee1("keshari", 27, 3000),
                new Employee1("gupta", 26, 5000),
                new Employee1("monu", 22, 8000));

        java.util.List<Employee1> listSortedEmployee =list.stream().sorted((e1, e2)->e1.getName().compareTo(e2.getName())).collect(Collectors.toList());
        System.out.println(listSortedEmployee);

        System.out.println("===========================================================");

        java.util.List<Employee1> list2 =list.stream().sorted(Comparator.comparing(Employee1::getName)).collect(Collectors.toList());
        System.out.println(list2);

        System.out.println("Sorting age wise");
        List<Employee1> sortByAge=list.stream().sorted(Comparator.comparingInt(Employee1::getAge)).collect(Collectors.toList());
        sortByAge.forEach(System.out::println);

        System.out.println();

        List<Employee1> sortBySal=list.stream().sorted(Comparator.comparingDouble(Employee1::getSalary)).collect(Collectors.toList());
        sortBySal.forEach(System.out::println);
    }

}
