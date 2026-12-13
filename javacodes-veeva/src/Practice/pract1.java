package src.Practice;
class negativeSalaryException extends Exception{
    negativeSalaryException(String message){
    super(message);}
}
class Employee{
    private int employeeId;
    private int salary;
    private String employeeName;
    private String department;
    static int count;

    Employee(){
        this(1,"rahul",20000,"cse");
    }
    Employee(int employeeId,String employeeName,int salary,String department){
        count++;
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
        this.department=department;
    }
    public void setEmployeeId(int id){
        this.employeeId=id;
    }
    public void setSalary(int sal) throws negativeSalaryException {
        if(sal<0){
            throw new negativeSalaryException("salary cannot be negative");
        }
        this.salary=sal;
    }
    public void setEmployeeName(String name){
        this.employeeName=name;
    }
    public void setDepartment(String dept){
        this.department=dept;
    }
    public int getEmployeeId(){
        return this.employeeId;
    }
    public int getSalary(){
        return this.salary;
    }
    public String getEmployeeName(){
        return this.employeeName;
    }
    public String getDepartment(){
        return this.department;
    }
    public void displayDetails(){
        System.out.println("employeeid"+this.employeeId+"\n"+"employeeName"+this.employeeName+"\n"+"employeeSalary"
        +this.salary+"\n"+"department"+this.department);
    }
    static void getCount(){
        System.out.println(count);
    }
}
public class pract1 {
    public static void main(String [] args){

    }
}
