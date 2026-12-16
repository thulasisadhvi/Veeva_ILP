package src.LamdaExpressions;

interface Greeting{
    abstract void greeet();
}
public class zeroParam {
    public static void main(String [] args){
        Greeting greet= ()->{
            System.out.println("helloo its a greet");
        };
        greet.greeet();
    }
}
