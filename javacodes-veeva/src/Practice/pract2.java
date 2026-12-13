package src.Practice;
class person{
    static int count;
    String name;
    int age;
    person(String name ,int age ){
        count++;
        this.name=name;
        this.age=age;
    }
}
class employee extends person{
    int salary;
    int bonus;
    employee(String name, int age,int salary) {
       this(name,age,salary,0);
    }
    employee(String name, int age,int salary ,int bonus) {
        super(name, age);
        this.salary=salary;
        this.bonus=bonus;
    }

}
class manager extends employee{
    int stocks;
    manager(String name, int age, int salary) {
        this(name, age, salary,0);
    }
    manager(String name, int age, int salary,int stocks) {
        super(name, age, salary);
        this.stocks=stocks;
    }
}
public class pract2 {
    public static  void main(String [] args){

    }
}
