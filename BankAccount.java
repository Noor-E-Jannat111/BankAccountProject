
public class BankAccount {

    
    private String accountNumber;
    private double balance;

    
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    
    public double getBalance() {
        return balance;
    }

    
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposit successful.");
    }

    

    public void withdraw(double amount) {

        if (balance - amount < 0) {
            System.out.println("Error: Insufficient balance.");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        }

    }


    
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

}