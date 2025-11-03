package gr.aueb.cf.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.logging.Logger;

public class OverdraftJointAccount extends JointAccount {

    // Property Declaration
    private double overdraftLimit;

    // Constructor
    public OverdraftJointAccount(String[] accountHolders, double initialBalance, double overdraftLimit) {
        super(accountHolders, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    // Method to Deposit Funds
    public void deposit(double amount) {
        if (amount > 0) {
            super.balance += amount; // Assuming balance is protected or accessible
        }
    }

    // Method to Withdraw Funds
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

    // Method to Check Current Balance
    public double checkBalance() {
        return super.balance; // Assuming balance is protected or accessible
    }

    // Method to Set Overdraft Limit
    public void setOverdraftLimit(double limit) {
        if (limit >= 0) {
            this.overdraftLimit = limit;
        } else {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
    }

    // Method to Get Overdraft Limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public class OverdraftJointAccount {
        // Constructor for OverdraftJointAccount
        public OverdraftJointAccount() {
            // No parameters
            // No logic or initialization code
        }
    }

    public class OverdraftJointAccount extends SuperclassName {
        // Constructor for OverdraftJointAccount
        public OverdraftJointAccount(User holder, String iban, double balance, User secondHolder) {
            super(holder, iban, balance, secondHolder);
        }
    }

    public void withdraw(double amount, String ssn) 
        throws SsnNotValidException, InsufficientAmountException 
    {
        try {
            if (amount < 0) {
                throw new InsufficientAmountException(amount);
            }
            
            if (!isSsnValid(ssn)) {
                throw new SsnNotValidException(ssn);
            }
            
            double newBalance = getBalance() - amount;
            setBalance(newBalance);
        } catch (SsnNotValidException | InsufficientAmountException e) {
            System.err.println("Error: withdrawal");
            throw e;
        }
    }
}