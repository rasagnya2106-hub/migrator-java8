package gr.aueb.cf.model;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal; 
import java.util.Objects; 
import java.util.Optional;

public class JointAccount extends Account {

    // Member Variables
    private User secondHolder = new User(); // Initialize secondHolder with a new User instance

    // Optional: Constructor
    // Define a constructor that may initialize secondHolder if needed

    // Optional: Getter Method for secondHolder
    // public User getSecondHolder() {
    //     return secondHolder; // Return the secondHolder instance
    // }

    // Optional: Setter Method for secondHolder
    // public void setSecondHolder(User newHolder) {
    //     secondHolder = newHolder; // Update secondHolder with newHolder
    // }

    public class JointAccount {
        public JointAccount() {
            // Constructor with no parameters
            // No logic or initialization code
        }
    }

    public class JointAccount {
        private User secondHolder;

        public JointAccount(User secondHolder) {
            this.secondHolder = secondHolder;
        }
    }

    public class JointAccount extends Account {
        private User secondHolder;

        public JointAccount(User holder, String iban, double balance, User secondHolder) {
            super(holder, iban, balance);
            this.secondHolder = secondHolder;
        }
    }

    public class JointAccount extends Account {
        private User secondHolder;

        public JointAccount(User holder, String iban, double balance, User secondHolder) {
            super(holder, iban, balance);
            this.secondHolder = secondHolder;
        }

        public User getSecondHolder() {
            return secondHolder;
        }
    }

    @Override
        public boolean isSsnValid(String ssn) {
            boolean superValidation = super.isSsnValid(ssn);
            String secondHolderSsn = (secondHolder != null) ? secondHolder.getSsn() : null;

            return superValidation || (secondHolderSsn != null && secondHolderSsn.equals(ssn));
        }

    public void setSecondHolder(User secondHolder) {
        this.secondHolder = secondHolder;
    }

    public String toString() {
        String result = "JointAccount{ First Holder =" + getHolder() +
                        ", secondHolder=" + secondHolder + 
                        ", iban=" + getIban() + 
                        ", balance=" + getBalance() + '}';
        return result;
    }
}