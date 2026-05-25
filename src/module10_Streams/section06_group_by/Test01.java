package module10_Streams.section06_group_by;

/*Collectors.groupingBy() divideselements of a stream into groups based on a classification function.
Internally, it uses a Map<K, List<V>> by default,*/

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    String dept;
    String name;
    Employee(String dept, String name) {
        this.dept = dept;
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "dept='" + dept + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}




public class Test01 {

    static void main() {
        List<Employee> list = List.of(
                new Employee("IT", "Ram"),
                new Employee("IT", "Kiran"),
                new Employee("HR", "Arjun")
        );


        Map<String, List<Employee>> result=list.stream().collect(Collectors.groupingBy(emp->emp.getDept()));
  //because employees belonging to same department are grouped together.


        System.out.println(result);

    }
}
