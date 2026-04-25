public class BankAccount {
    private double balance;
    public BankAccount(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }
    public double withdraw(double amount) {
        try {
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds");

            }
            balance -= amount;
            return balance;

        }catch (InsufficientFundsException e) {
            System.out.println("error balance");
            return balance;

        }

    }
}
