import java.util.InputMismatchException;
import java.util.Scanner;

public class Driver {
    private static final Scanner scanner = new Scanner(System.in);
    public static double readAmount() throws InputMismatchException {
        return scanner.nextDouble();
    }
    public static double readPositiveAmount(String message) {
        while (true) {
            try {
                System.out.print(message);

                double amount = readAmount();

                if (amount < 0) {
                    System.out.println("Amount cannot be negative.");
                    continue;
                }

                return amount;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        double balance = readPositiveAmount("Enter account balance: ");

        BankAccount account = new BankAccount(balance);

        while (true) {
            double withdrawalAmount = readPositiveAmount("Enter withdrawal amount: ");

            double oldBalance = account.getBalance();
            double newBalance = account.withdraw(withdrawalAmount);

            if (newBalance < oldBalance) {
                System.out.println("Withdrawal successful.");
                System.out.println("Old balance: " + oldBalance);
                System.out.println("Withdrawal amount: " + withdrawalAmount);
                System.out.println("New balance: " + newBalance);
                break;
            }
    }
}
