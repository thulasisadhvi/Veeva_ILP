package src.Streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee {
     int id;
     String name;
     String department;
     double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}
public class practice {
    public static void main(String [] args){
        List<Employee> employees = List.of(
                new Employee(101, "Aarav",   "Engineering", 95000),
                new Employee(102, "Priya",   "HR",          55000),
                new Employee(103, "Rohan",   "Engineering", 110000),
                new Employee(104, "Sneha",   "Finance",     78000),
                new Employee(105, "Vikram",  "Marketing",   62000),
                new Employee(106, "Ananya",  "Finance",     85000),
                new Employee(107, "Karthik", "Engineering", 72000),
                new Employee(108, "Meera",   "HR",          60000)
        );
        employees.stream()
                .filter(a->a.salary>90000)
                .forEach(a->System.out.print(a.name+"\t"));
        System.out.println();

        List<String> ls=employees.stream()
                .map(a->a.name)
                .collect(Collectors.toList());
        System.out.println(ls);

        Optional<Employee> highestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee->Employee.salary));

        highestPaid.ifPresent(emp -> System.out.println("Highest Paid: " + emp.name));

        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(e->e.department));

        Map<String, Long> deptCount = employees.stream()
                .collect(Collectors.groupingBy(
                        e->e.department,
                        Collectors.counting()
                ));

    }
}
