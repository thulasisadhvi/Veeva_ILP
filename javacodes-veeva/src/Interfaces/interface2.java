package src.Interfaces;

interface Printable{
    void print();
    default void printTwice(){
        print();
        print();
    }
}
class Report implements Printable{
    String title;
    Report(String title){
        this.title=title;
    }

    @Override
    public void print() {
        System.out.println(this.title);
    }
}
class invoice implements Printable{
    int invNo;
    invoice(int invNo){
        this.invNo=invNo;
    }

    @Override
    public void print() {
        System.out.println(this.invNo);
    }
}

public class interface2 {
    public static void main(String[] args){
        Printable p1=new Report("project title");
        p1.printTwice();
        Printable p2=new invoice(234);
        p2.printTwice();
    }
}
