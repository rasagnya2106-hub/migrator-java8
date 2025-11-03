package gr.aueb.cf.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class OverdraftAccount extends Account {

    // Attributes
    private double overdraftLimit;

    // Constructor
    public OverdraftAccount(double initialBalance, double overdraftLimit) {
        super(initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            super.balance += amount; // Assuming balance is protected or accessible
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0) {
            if ((super.balance + overdraftLimit) >= amount) {
                super.balance -= amount; // Assuming balance is protected or accessible
            } else {
                throw new IllegalArgumentException("Withdrawal exceeds overdraft limit");
            }
        } else {
            throw new IllegalArgumentException("Cannot withdraw negative amount");
        }
    }

    // Method to get overdraft limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Method to set overdraft limit
    public void setOverdraftLimit(double limit) {
        if (limit >= 0) {
            this.overdraftLimit = limit;
        } else {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
    }

    public class OverdraftAccount {
        // Constructor for OverdraftAccount
        public OverdraftAccount() {
            // This constructor is public and does not take any parameters
            // Currently, it does not perform any operations or initialize any fields
        }
    }

    public class OverdraftAccount extends Account {
        // Constructor for OverdraftAccount
        public OverdraftAccount(User holder, String iban, double balance) {
            super(holder, iban, balance);
        }
    }

    public void withdraw(double amount, String ssn) throws SsnNotValidException, InsufficientAmountException {
        try {
            if (amount <= 0) {
                throw new InsufficientAmountException(amount);
            }
            
            if (!isSsnValid(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            
            double currentBalance = getBalance();
            double newBalance = currentBalance - amount;
            setBalance(newBalance);
            
        } catch (InsufficientAmountException | SsnNotValidException e) {
            System.err.println("Error: Withdrawal - " + e.getMessage());
            throw e;
        }
    }
}