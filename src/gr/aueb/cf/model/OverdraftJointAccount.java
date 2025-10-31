package gr.aueb.cf.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.logging.Logger;

public class OverdraftJointAccount extends JointAccount {

    // Attributes specific to overdraft functionality
    private double overdraftLimit;
    private double overdraftFee;

    // Constructor for OverdraftJointAccount
    public OverdraftJointAccount(double initialBalance, double overdraftLimit, double overdraftFee) {
        super(initialBalance);
        this.overdraftLimit = overdraftLimit;
        this.overdraftFee = overdraftFee;
    }

    // Method to check if the account is in overdraft
    public boolean isInOverdraft() {
        return getBalance() < 0;
    }

    // Method to apply an overdraft limit
    public void setOverdraftLimit(double limit) {
        this.overdraftLimit = limit;
    }

    // Method to calculate interest on the overdraft amount
    public double calculateOverdraftInterest(double interestRate) {
        if (isInOverdraft()) {
            double overdraftAmount = Math.abs(getBalance());
            return overdraftAmount * interestRate;
        } else {
            return 0;
        }
    }

    // Override method from JointAccount if necessary
    @Override
    public String toString() {
        return super.toString() + ", Overdraft Limit: " + overdraftLimit + ", Overdraft Fee: " + overdraftFee;
    }

    public class OverdraftJointAccount {
        // Constructor for OverdraftJointAccount
        public OverdraftJointAccount() {
            // This constructor does not take any parameters
            // No initialization logic is present
        }
    }

    public class OverdraftJointAccount extends JointAccount {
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