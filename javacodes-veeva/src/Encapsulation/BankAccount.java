package src.Encapsulation;

class InsufficientFundsException extends Exception{
    InsufficientFundsException(String message){
        super(message);
    }
}
public class BankAccount {
    private String accNo;

    private double balance;

    BankAccount(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("deposit successful!");
        System.out.println("Remaining balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance");
        }
        balance -= amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }


    public static void main(String[] args)  {
        BankAccount acc = new BankAccount("234", 20.00);
        acc.deposit(70.00);
        try {
            acc.withdraw(3000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Available balance: " + acc.getBalance());
    }
}

