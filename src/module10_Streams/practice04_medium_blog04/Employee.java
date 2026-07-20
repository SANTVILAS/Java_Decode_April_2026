package module10_Streams.practice04_medium_blog04;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("Employee[id=%d, name=%s, department=%s, salary=%.2f]",
                id, name, department, salary);
    }
    
    public static void main(String[] args) {
		
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "John Smith", "IT", 75000.0));
        employees.add(new Employee(2, "Sarah Johnson", "HR", 65000.0));
        employees.add(new Employee(3, "John Smith", "Marketing", 70000.0));  // Duplicate name
        employees.add(new Employee(4, "Mike Wilson", "IT", 80000.0));
        employees.add(new Employee(5, "Sarah Johnson", "Finance", 90000.0)); // Duplicate name
        employees.add(new Employee(6, "Emily Brown", "HR", 62000.0));
        
        
        Set<String> seenName = new HashSet<String>();
        
       List<Employee> uniqueEmployee= employees.stream()
        .filter(emp->!seenName.add(emp.getName())).collect(Collectors.toList());
        
       System.out.print(uniqueEmployee);
        
        
	}
}
