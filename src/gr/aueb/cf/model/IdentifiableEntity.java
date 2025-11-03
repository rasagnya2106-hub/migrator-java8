package gr.aueb.cf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class IdentifiableEntity {
    
    // Field Declaration
    private long id;

    // Getter Method
    public long getId() {
        // Functionality: Return the value of the id field
        return id;
    }

    // Setter Method
    public void setId(long value) {
        // Functionality: Set the value of the id field
        id = value;
    }

    // Optional Constructor
    public IdentifiableEntity(long initialId) {
        // Functionality: Initialize the id field with the provided value
        id = initialId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}