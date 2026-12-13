package src.Practice;
class payment{
    public void processPayment(){
        System.out.println("payment processing");
    }

}
class CreditCardPayment extends payment{
    @Override
    public void processPayment(){
        System.out.println("payment processing by credit card");
    }
}
class UpiPayment extends payment{
    @Override
    public void processPayment(){
        System.out.println("payment processing by upi");
    }
}
class NetBankingPayment extends payment{
    @Override
    public void processPayment(){
        System.out.println("payment processing by net banking");
    }
    public int add(int a,int b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return a+b+c;
    }
    public double add(double a,double b){
        return a+b;
    }
}
public class pract3 {
    public static void main(String[]args){

    }
}
