public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();

        SavingsAccount saving =
                new SavingsAccount("Sham", "SA123", 400000, 2.5);

        CurrentAccount current =
                new CurrentAccount("Kumar", "AF456", 500000, 2000);

        bank.addAccount(saving);
        bank.addAccount(current);

        saving.deposit(1000);
        saving.addInterest();

        bank.transferFunds("SA123", "AF456", 5000);
    }
}
