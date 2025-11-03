package gr.aueb.cf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class JointAccount extends Account {
    
    // Member Variables
    private User secondHolder = new User();

    // Constructor (Optional)
    // Define a constructor that may initialize secondHolder if needed

    // Methods (Optional)
    // Define methods to manage secondHolder, such as getters and setters

    // Documentation
    // Comment on the purpose of JointAccount and its relationship with Account and User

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

    public boolean isSsnValid(String ssn) {
        boolean booleanResult = super.isSsnValid(ssn);
        if (secondHolder != null) {
            String secondHolderSsn = secondHolder.getSsn();
            return booleanResult || secondHolderSsn.equals(ssn);
        } else {
            return booleanResult;
        }
    }

    public void setSecondHolder(User secondHolder) {
        this.secondHolder = secondHolder;
    }

    @Override
    public String toString() {
        return "JointAccount{ First Holder =" + getHolder() +
               ", secondHolder=" + secondHolder + 
               ", iban=" + getIban() + 
               ", balance=" + getBalance() + '}';
    }
}