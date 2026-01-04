public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accountHolder,
                          String accountNumber,
                          double balance,
                          double interestRate) {
        super(accountHolder, accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        System.out.println("Interest added: " + interest);
    }

    public double getInterestRate() {
        return interestRate;
    }
}
