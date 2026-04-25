public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message + " this is a insufficient funds");
    }

}
