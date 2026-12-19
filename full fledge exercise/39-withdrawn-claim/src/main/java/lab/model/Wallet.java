package lab.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.Instant;

@Entity
public class Wallet {
    @Id public String id;
    @Column(unique = true, nullable = false) public String email;
    @JsonIgnore public String passwordHash;
    public String role;
    public long cents;
    public boolean archived;
    public Instant archivedAt;
    @Version @JsonIgnore public Long version;

    protected Wallet() {}

    public Wallet(String id, String email, String hash, String role, long cents) {
        this.id = id;
        this.email = email;
        this.passwordHash = hash;
        this.role = role;
        this.cents = cents;
    }
}
