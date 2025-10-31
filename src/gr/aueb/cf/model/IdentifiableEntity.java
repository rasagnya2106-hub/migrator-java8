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
        return id;
    }

    // Setter Method
    public void setId(long value) {
        id = value;
    }

    // Optional Constructor
    public IdentifiableEntity(long initialId) {
        id = initialId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}