package gr.aueb.cf.exceptions;

import java.lang.Exception;

public class InsufficientBalanceException extends Exception {

    private static final long serialVersionUID = 1234L;

    public InsufficientBalanceException(String message) {
        super(message);
    }

    public class InsufficientBalanceException extends Exception {

        public InsufficientBalanceException() {
            // No parameters
            // No operations or field initializations
        }
    }

    public class InsufficientBalanceException extends Exception {

        public InsufficientBalanceException(double balance, double amount) {
            super(String.format("Insufficient Balance %.2f for amount %.2f", balance, amount));
        }
    }
}