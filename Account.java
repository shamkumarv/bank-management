public class Account {
    private String accountHolder;
    private String accountNumber;
    protected double balance;

    public Account(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    
   public void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited. New balance is: " + balance);
    }
    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn. New balance is: " + balance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    
    public void checkBalance() {
        System.out.println("Balance is: " + balance);
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
}