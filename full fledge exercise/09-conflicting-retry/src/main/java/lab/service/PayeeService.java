package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class PayeeService {
    private static final String KIND = "payees";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public PayeeService(Records records, Directory directory, Payments payments) {
        this.records = records;
        this.directory = directory;
        this.payments = payments;
    }

    public List<Entry> list(String user) {
        return records.list(user, KIND).stream().filter(p -> !p.state.equals("REMOVED")).toList();
    }

    public Entry create(String user, Records.Draft form) {
        require(form.label() != null && !form.label().isBlank(), 400, "label required");
        String label = form.label().strip();
        long amount = form.cents();
        label = label.toLowerCase(Locale.ROOT);
        directory.active(label);
        require(!label.equals(user), 400, "self payee");
        for (Entry existing : list(user)) {
            require(!existing.state.equals("PENDING"),409,"duplicate payee");
        }
        return records.insert(user, KIND, label, "ACTIVE", 0);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        require(!row.state.equals("REMOVED"),409,"removed payee");
        switch (action) {
            case "favorite" -> row.state = "FAVORITE";
            case "remove" -> row.state = "REMOVED";
            case "pay" -> {
                payments.send(user, new Payments.Order(row.label, amount, UUID.randomUUID().toString()));
                row.cents += amount;
            }
            default -> throw new Problem(400,"unknown action");
        }
        return row;
    }
}
