package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class ClaimService {
    private static final String KIND = "claims";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public ClaimService(Records records, Directory directory, Payments payments) {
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
        require(amount > 0,400,"invalid claim");
        for (Entry existing : list(user)) {
            require(!existing.label.equalsIgnoreCase(label) || existing.state.equals("WITHDRAWN"),409,"duplicate claim");
        }
        return records.insert(user, KIND, label, "OPEN", amount);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        require(!row.state.equals("WITHDRAWN"),409,"withdrawn");
        switch (action) {
            case "amend" -> {
                require(!row.state.equals("WITHDRAWN"),409,"already filed");
                require(amount > 0,400,"invalid amendment");
                row.cents += amount;
            }
            case "submit" -> row.state = "FILED";
            case "withdraw" -> row.state = "WITHDRAWN";
            default -> throw new Problem(400,"unknown action");
        }
        return row;
    }
}
