package gr.aueb.cf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class User extends IdentifiableEntity {

    // Attributes
    private String firstName;
    private String lastName;
    private String ssn;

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

        public User(String firstName, String lastName, String ssn) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.ssn = ssn;
        }

        public String getFirstName() {
            return this.firstName;
        }

        public String getLastName() {
            return this.lastName;
        }

        public String getSsn() {
            return this.ssn;
        }

        @Override
        public String toString() {
            return "User{" +
                   "firstName='" + this.firstName + '\'' +
                   ", lastName='" + this.lastName + '\'' +
                   ", ssn='" + this.ssn + '\'' +
                   '}';
        }
    }
}