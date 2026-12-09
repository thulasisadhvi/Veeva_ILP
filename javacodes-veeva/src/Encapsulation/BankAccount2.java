package src.Encapsulation;
class  LowBalanceException extends Exception{
    LowBalanceException(String message){
        super(message);
    }
}
class Wallet{
    private String walletId;
    private double balance;
    Wallet(String walletId, double balance){
        this.walletId=walletId;
        this.balance=balance;
    }
    public void addMoney(double amount){
        this.balance+=amount;
    }
    public void spend(double amount) throws LowBalanceException {
       if(amount>this.balance){
           throw new LowBalanceException("low balance you cant spend");
       }
       this.balance-=amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + this.balance);
    }
    public double getBalance(){
        return this.balance;
    }
}
public class BankAccount2 {
    public static void main(String [] args){
        Wallet w=new Wallet("234",60000);
        w.addMoney(20000);
        try{
            w.spend(800000);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Available balance: " + w.getBalance());

    }
}
