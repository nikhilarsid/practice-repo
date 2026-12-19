package lab.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Entry {
    @Id @GeneratedValue public Long id;
    public String owner;
    public String kind;
    public String label;
    public String state;
    public long cents;
    @JsonIgnore @Version public Long version;

    protected Entry() {}
    public Entry(String owner, String kind, String label, String state, long cents) {
        this.owner = owner;
        this.kind = kind;
        this.label = label;
        this.state = state;
        this.cents = cents;
    }
}
