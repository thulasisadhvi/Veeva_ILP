package src.abstractionAndPolymorphism;

import java.util.ArrayList;
import java.util.List;

abstract class Appliance{
    abstract public double unitsUsed();
}
class Fan extends Appliance{
    int watts;
    int hours;
    Fan(int watts,int hours){
        this.watts=watts;
        this.hours=hours;
    }
    @Override
    public double unitsUsed() {
        return (double) (watts*hours)/1000;
    }
}
class Heater extends Appliance{
    int watts;
    int hours;
    Heater(int watts,int hours){
        this.watts=watts;
        this.hours=hours;
    }
    @Override
    public double unitsUsed() {
        return (double) (watts * hours) /1000;
    }
}
class ApplianceUtil{
    static double totalUnits=0;
    static double totalUnits(List<Appliance> list){
        for(Appliance a:list){
            totalUnits+=a.unitsUsed();
        }
        return totalUnits;
    }
}
public class abs2 {
    public static void main(String[] args){
        List<Appliance>a=new ArrayList<>();
        Appliance obj=new Fan(24,5);
        Appliance obj2=new Heater(36,8);
        a.add(obj);
        a.add(obj2);
        System.out.println(ApplianceUtil.totalUnits(a));
    }
}
