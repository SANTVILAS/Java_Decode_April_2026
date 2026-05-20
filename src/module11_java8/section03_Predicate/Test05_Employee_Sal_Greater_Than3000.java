package module11_java8.section03_Predicate;


import java.util.ArrayList;
import java.util.function.Predicate;

class Employee {
    String name;
    int salary;

    public Employee(String name, int salary) {
        super();
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", salary=" + salary + "]";
    }
}

public class Test05_Employee_Sal_Greater_Than3000 {

    static void main() {


        ArrayList<Employee> l = new ArrayList<Employee>();
        l.add(new Employee("santvilas", 5000));
        l.add(new Employee("Hanvilas", 3000));
        l.add(new Employee("Premvilas", 7000));
        l.add(new Employee("Monu", 1000));


        Predicate<Employee> p1 = s->s.salary>3000;

        for(Employee e:l){
            if(p1.test(e)){
                System.out.println(e.name+"  "+e.salary);
            }
        }


    }
}
