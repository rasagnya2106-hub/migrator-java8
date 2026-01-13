package gr.aueb.cf.exceptions;

public class InsufficientBalanceException extends Exception {
    private static final long serialVersionUID = 918293849182938L;

    public InsufficientBalanceException() {}

    public InsufficientBalanceException(double balance, double amount) {
        super("Insufficient Balance " + balance + " for amount " + amount);
    }
}