package src.Inheriatance;

import java.awt.desktop.SystemEventListener;

class employee{
    String name;
    int baseSalary;
    employee(String name,int baseSalary){
        this.name=name;
        this.baseSalary=baseSalary;
    }

    public int caliculateSalary() {
        return baseSalary;

    }
}
class manager extends employee{
    int bonus;
    manager(String name, int baseSalary, int bonus) {
        super(name, baseSalary);
        this.bonus=bonus;
    }
    @Override
    public int caliculateSalary(){
        return super.caliculateSalary()+bonus;
    }
}
class devloper extends employee{
    int overtimeHours;
    int rate;
    devloper(String name,int baseSalary,int overtimeHours,int rate){
        super(name,baseSalary);
        this.overtimeHours=overtimeHours;
        this.rate=rate;
    }
    @Override
    public int caliculateSalary(){
        return super.caliculateSalary()+(overtimeHours*rate);
    }
}
public class inheritancedemo {
    public static void main(String[] args){
        employee m= new manager("sadhvi",200000,50000);
        System.out.println(m.caliculateSalary());
        employee dev=new devloper("thulasi",50000,30,22);
        System.out.println(dev.caliculateSalary());
    }
}
