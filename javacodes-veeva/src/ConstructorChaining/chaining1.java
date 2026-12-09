package src.ConstructorChaining;
 class Vehicle{
    String brand;
    Vehicle(String brand){
        this.brand=brand;
    }
}
class Car extends Vehicle{
     int doors;
    Car(String brand) {
        this(brand,4);
    }
    Car(String brand,int doors){
        super(brand);
        this.doors=doors;
    }
    public void prints(){
        System.out.println("name:"+this.brand);
        System.out.println("doors:"+this.doors);
    }
}

public class chaining1 {
     public static void main(String[] args) {
         Car x = new Car("BMW");
         x.prints();
         Car y=new Car("MG",6);
         y.prints();
     }
}
