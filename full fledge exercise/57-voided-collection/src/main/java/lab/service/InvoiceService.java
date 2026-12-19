package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class InvoiceService {
    private static final String KIND = "invoices";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public InvoiceService(Records records, Directory directory, Payments payments) {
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
        require(amount > 0,400,"positive invoice required");
        for (Entry existing : list(user)) {
            require(!existing.label.equalsIgnoreCase(label),409,"duplicate invoice");
        }
        return records.insert(user, KIND, label, "DUE", amount);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        require(!row.state.equals("CANCELLED"),409,"void invoice");
        require(!row.state.equals("PAID"),409,"settled");
        if (action.equals("void")) {
            require(!row.state.equals("PAID"),409,"partial settlement");
            row.state = "VOID";
        } else {
            require(action.equals("collect"),400,"unknown action");
            require(amount > 0 && amount <= row.cents,400,"invalid receipt");
            row.cents -= amount;
            row.state = row.cents == 0 ? "PAID" : "PARTIAL";
        }
        return row;
    }
}
