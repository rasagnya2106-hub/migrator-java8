package gr.aueb.cf.exceptions;

import java.io.Serial;
import java.lang.Exception;

public class SsnNotValidException extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;

    public SsnNotValidException(String message) {
        super(message);
    }
}

public class SsnNotValidException extends Exception {

    private static final long serialVersionUID = 1234L;

    public SsnNotValidException(String message) {
        super(message);
    }

    public class SsnNotValidException extends Exception {

        public SsnNotValidException(String ssn) {
            super(String.format("Ssn %s is not valid", ssn));
        }
    }
}