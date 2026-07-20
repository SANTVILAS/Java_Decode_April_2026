package module10_Streams.practice_blog05;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//. Given List<Employee>, Group them by Designation.
class Employeee{

    String name;
    String designation;

    public Employeee(String name, String designation) {
        this.name = name;
        this.designation = designation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Employeee{" +
                "name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
public class Test04 {

    static void main() {

        List<Employeee> employees = Arrays.asList(
                new Employeee("Alice", "Developer"),
                new Employeee("Bob", "Manager"),
                new Employeee("Charlie", "Developer"),
                new Employeee("David", "Manager"),
                new Employeee("Eve", "Designer")
        );


        Map<String, List<Employeee>> groupedByDesignation = employees.stream()
                .collect(Collectors.groupingBy(Employeee::getDesignation));

        System.out.println(groupedByDesignation);
    }
}
