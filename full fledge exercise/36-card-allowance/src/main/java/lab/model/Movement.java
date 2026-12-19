package lab.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"sender", "reference"}))
public class Movement {
    @Id @GeneratedValue public Long id;
    public String sender;
    public String recipient;
    public String reference;
    public long cents;
    public LocalDate posted;

    protected Movement() {}

    public Movement(String from, String to, String reference, long amount, LocalDate date) {
        this.sender = from;
        this.recipient = to;
        this.reference = reference;
        this.cents = amount;
        this.posted = date;
    }
}
