package src.Practice;
interface insurable{
    int insuranceMoney =200000;//in Java it forces Interface were able to be a public static final So final variables must be initialized
    public default void diplay(){
        System.out.println("insurance applied");
    }
    public static void print(){
        System.out.println("insurance money"+insuranceMoney);
    }
}
abstract class vehicle{
    int vehicleNo;
    abstract public int calculateRentalCost(int hours,int price);
    vehicle(int vehicleNo){
        this.vehicleNo=vehicleNo;
    }
}
class Car extends vehicle implements insurable{
    int noOfWheels;
    Car(int vehicleNo,int noOfWheels) {
        super(vehicleNo);
        this.noOfWheels=noOfWheels;
    }
    @Override
    public int calculateRentalCost(int hours,int price){
        return hours*price;
    }
}
class bike extends vehicle implements insurable{
    int noOfWheels;
    bike(int vehicleNo,int noOfWheel) {
        super(vehicleNo);
        this.noOfWheels=noOfWheels;
    }

    @Override
    public int calculateRentalCost(int hours,int price){
        return hours*price;
    }
}
class truck extends vehicle implements insurable{
    int noOfWheels;
    truck(int vehicleNo,int noOfWheel) {
        super(vehicleNo);
        this.noOfWheels=noOfWheels;
    }

    @Override
    public int calculateRentalCost(int hours,int price){
        return hours*price;
    }
}

public class pract5 {
    public static void main(String [] args){

    }
}
