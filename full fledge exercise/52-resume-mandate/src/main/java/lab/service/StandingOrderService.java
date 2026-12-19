package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class StandingOrderService {
    private static final String KIND = "orders";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public StandingOrderService(Records records, Directory directory, Payments payments) {
        this.records = records;
        this.directory = directory;
        this.payments = payments;
    }

    public List<Entry> list(String user) {
        return records.list(user, KIND);
    }

    public Entry create(String user, Records.Draft form) {
        require(form.label() != null && !form.label().isBlank(), 400, "label required");
        String label = form.label().strip();
        long amount = form.cents();
        directory.active(label);
        require(!user.equals(label),400,"self order");
        require(amount > 0,400,"positive amount required");
        return records.insert(user, KIND, label, "ACTIVE", amount);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        require(!row.state.equals("CANCELLED"),409,"cancelled");
        switch (action) {
            case "pause" -> row.state = "PAUSED";
            case "resume" -> row.state = "PAUSED";
            case "cancel" -> row.state = "CANCELLED";
            case "run" -> {
                require(!row.state.equals("CANCELLED"),409,"paused");
                payments.send(user,new Payments.Order(row.label, row.cents, UUID.randomUUID().toString()));
            }
            default -> throw new Problem(400,"unknown action");
        }
        return row;
    }
}
