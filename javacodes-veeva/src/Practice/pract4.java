package src.Practice;

import java.util.ArrayList;
import java.util.List;

class TypeEmployee{
    int salary;
    public void Payment(){
        System.out.println("payment processing");
    }

}
class FullTimeEmployee extends TypeEmployee{
    //int salary;  variable hiding
    FullTimeEmployee(int salary){
        this.salary=salary;
    }
    @Override
    public void Payment(){
        System.out.println("payment to full time employee");
    }
}
class PartTimeEmployee extends TypeEmployee{
    PartTimeEmployee(int salary){
        this.salary=salary;
    }
    @Override
    public void Payment(){
        System.out.println("payment to part time employee");
    }
}
class ContractEmployee extends TypeEmployee {
    ContractEmployee(int salary){
        this.salary=salary;
    }
    @Override
    public void Payment() {
        System.out.println("payment to contract employee");
    }
}
public class pract4 {
    public static void main(String [] args){
        int totalSalary=0;
        List<TypeEmployee> array=new ArrayList<>();
        TypeEmployee e1=new ContractEmployee(50000);
        TypeEmployee e2=new PartTimeEmployee(30000);
        TypeEmployee e3=new FullTimeEmployee(100000);
        array.add(e1);
        array.add(e2);
        array.add(e3);
        for(TypeEmployee e: array){
            totalSalary+=e.salary;
        }
        System.out.println(totalSalary);


    }
}
