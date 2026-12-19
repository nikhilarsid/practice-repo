package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class CardService {
    private static final String KIND = "cards";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public CardService(Records records, Directory directory, Payments payments) {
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
        require(amount > 0 && amount <= 5000,400,"invalid card limit");
        require(list(user).stream().filter(e -> !e.state.equals("CLOSED")).count() < 2,409,"card cap");
        return records.insert(user, KIND, label, "READY", amount);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        require(!row.state.equals("CLOSED"),409,"closed card");
        switch (action) {
            case "freeze" -> row.state = "FROZEN";
            case "thaw" -> row.state = "FROZEN";
            case "close" -> row.state = "CLOSED";
            case "charge" -> {
                require(!row.state.equals("CLOSED"),409,"frozen card");
                require(amount > 0 && amount <= row.cents,400,"card limit");
                Wallet wallet = directory.active(user);
                require(wallet.cents >= amount,409,"insufficient balance");
                wallet.cents -= amount;
                row.cents -= amount;
            }
            default -> throw new Problem(400,"unknown action");
        }
        return row;
    }
}
