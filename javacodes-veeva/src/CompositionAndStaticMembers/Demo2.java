package src.CompositionAndStaticMembers;

class Processor {
    String model;
    double speedGHz;
    Processor(String model, double speedGHz) {
        this.model = model;
        this.speedGHz = speedGHz;
    }
}
class Computer {
    String name;
    Processor processor;
    Computer(String name, Processor processor) {
        this.name = name;
        this.processor = processor;
    }
    public String getDetails() {
        return "Computer: " + name +
                ", Processor: " + processor.model +
                ", Speed: " + processor.speedGHz + " GHz";
    }
}
class Employee{
    static int counter=0;
    Employee(){
        counter++;
    }
    static  int getCount(){
        return counter;
    }
}
public class Demo2 {
    public static void main(String [] args){
        Processor p = new Processor("Intel i7", 3.5);
        Computer c = new Computer("HP Laptop", p);
        System.out.println(c.getDetails());
    }
}
/*
Constructor injection
	During object creation
class Processor {
    String model;

    Processor(String model) {
        this.model = model;
    }
}

class Computer {
    Processor processor;

    Computer(Processor processor) {
        this.processor = processor;
    }
}

Setter injection
After object creation
class Processor {
    String model;

    Processor(String model) {
        this.model = model;
    }
}

class Computer {
    Processor processor;

    void setProcessor(Processor processor) {
        this.processor = processor;
    }
}
Method injection
When calling a particular method
class Processor {
    String model;

    Processor(String model) {
        this.model = model;
    }
}

class Computer {

    void displayProcessor(Processor processor) {
        System.out.println(processor.model);
    }
}
 */