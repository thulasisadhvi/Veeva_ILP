package src.LamdaExpressions;

import java.util.ArrayList;
import java.util.function.Predicate;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}
public class pract6 {
    public static void main(String[] args){
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ram", 40000));
        employees.add(new Employee("Sam", 60000));
        employees.add(new Employee("John", 75000));
        Predicate<Employee> salaryCompare=a->a.salary>50000;
        for(Employee e : employees){
            if (salaryCompare.test(e)) {
                System.out.println(e.name + " : " + e.salary);
            }

        }



    }
}
