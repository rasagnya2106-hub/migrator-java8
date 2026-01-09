package gr.aueb.cf.exceptions;

public class InsufficientAmountException extends Exception {
    private static final long serialVersionUID = 1234L;

    public InsufficientAmountException(double amount){
        super("Amount " + amount + " is negative");
    }
}