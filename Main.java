
public class Main {

    public static void main(String[] args) {

        // Create a new account
        BankAccount account = new BankAccount("123456", 1000);

        // Deposit amount
        account.deposit(500);

        // Withdraw amount
        account.withdraw(300);

        // Display account information
        account.displayAccountInfo();

    }

}