package gr.aueb.cf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class User extends IdentifiableEntity {

    // Attributes
    private String firstName; // Stores the first name of the user
    private String lastName;  // Stores the last name of the user
    private String ssn;       // Stores the Social Security Number of the user

    // Constructor (optional)
    User(String firstName, String lastName, String ssn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ssn = ssn;
    }

    // Getter for firstName
    String getFirstName() {
        return firstName;
    }

    // Setter for firstName
    void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter for lastName
    String getLastName() {
        return lastName;
    }

    // Setter for lastName
    void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter for ssn
    String getSsn() {
        return ssn;
    }

    // Setter for ssn
    void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public class User {
        public User() {
            // Constructor with no parameters
            // No logic or initialization code
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(String firstName, String lastName, String ssn) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.ssn = ssn;
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(User user) {
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.ssn = user.getSsn();
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getSsn() {
            return ssn;
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(User user) {
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.ssn = user.getSsn();
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getSsn() {
            return ssn;
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(User user) {
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.ssn = user.getSsn();
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getSsn() {
            return ssn;
        }
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        public User(User user) {
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.ssn = user.getSsn();
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getSsn() {
            return ssn;
        }
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public class User {
        private String firstName;
        private String lastName;
        private String ssn;

        @Override
        public String toString() {
            return "User{" +
                   "firstName='" + firstName + '\'' +
                   ", lastName='" + lastName + '\'' +
                   ", ssn='" + ssn + '\'' +
                   '}';
        }
    }
}