package gr.aueb.cf.exceptions;

import java.io.Serializable;
import java.lang.Exception;

public class InsufficientAmountException extends Exception {

    private static final long serialVersionUID = 1234L;

    public InsufficientAmountException(String message) {
        super(message);
    }

    public class InsufficientAmountException extends Exception {

        public InsufficientAmountException(double amount) {
            super("Amount " + amount + " is negative");
        }
    }
}