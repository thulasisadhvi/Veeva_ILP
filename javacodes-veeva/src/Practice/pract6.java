package src.Practice;

interface printable{
    abstract public void print();
    public default void diplay(){
        System.out.println("ISPRINTABLE");
    }
    public default void check(){
        System.out.println("can call this without override method not like different methos with same signature");
    }
    public static void checkstat(){
        System.out.println("static");
    }
}
interface Scannable{
    abstract public void scan();
    public default void diplay(){
        System.out.println("ISSCANNABLE");
    }
}
class MultiFunctionPrinter implements printable,Scannable{
    public void print(){
        System.out.println("printinggg");
    }

    @Override
    public void diplay() {
        printable.super.diplay();
        Scannable.super.diplay();
    }

    public void scan(){
        System.out.println("scaninggg");
    }

}
public class pract6 {
    public static void main(String[] args){
        printable p=new MultiFunctionPrinter();
    }
}
