package gr.aueb.cf.exceptions;

/**
 * @author Ntirintis John
 */
public record InsufficientBalanceException(double balance, double amount) extends Exception {
    private static final long serialVersionUID = 9182938173829178317L;

    public InsufficientBalanceException {
        super("Insufficient Balance " + balance + " for amount " + amount);
    }

    public InsufficientBalanceException() {
        this(0, 0);
    }
}