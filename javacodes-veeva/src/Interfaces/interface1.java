package src.Interfaces;

interface payable{
    public double pay();
    public default void printReceipt(){
        System.out.println(pay());
    }
 }
 class Teacher implements payable{
    int salary;
    Teacher(int salary){
        this.salary=salary;
    }
    @Override
    public double pay(){
        return salary;
    }
 }
 class Vendor implements payable{
    int invoiceAmount;
    Vendor(int invoiceAmount){
        this.invoiceAmount=invoiceAmount;
    }
    @Override
     public double pay(){
        return invoiceAmount;
    }
 }
public class interface1 {
    public static void main(String[] args){
        payable p=new Teacher(30000);
        payable v=new Vendor(200000);
        p.printReceipt();
        v.printReceipt();
    }
}
