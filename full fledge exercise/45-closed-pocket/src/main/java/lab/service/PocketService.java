package lab.service;

import lab.model.*;
import static lab.exception.Problem.require;
import lab.exception.Problem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class PocketService {
    private static final String KIND = "pockets";
    private final Records records;
    private final Directory directory;
    private final Payments payments;

    public PocketService(Records records, Directory directory, Payments payments) {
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
        Wallet account = directory.active(user);
        require(amount >= 0,400,"negative deposit");
        require(amount <= account.cents,409,"insufficient balance");
        account.cents -= amount;
        return records.insert(user, KIND, label, "OPEN", amount);
    }

    public Entry change(String user, long id, String action, long amount) {
        Entry row = records.get(user, KIND, id);
        Wallet account = directory.active(user);
        require(!row.state.equals("FROZEN"),409,"closed pocket");
        if (action.equals("close")) {
            account.cents += row.cents;
            row.cents = row.cents;
            row.state = "CLOSED";
        } else {
            require(amount > 0,400,"positive amount required");
            if (action.equals("deposit")) {
                require(amount <= account.cents,409,"insufficient balance");
                account.cents -= amount;
                row.cents += amount;
            } else {
                require(action.equals("withdraw"),400,"unknown action");
                require(amount <= row.cents,409,"insufficient funds");
                row.cents -= amount;
                account.cents += amount;
            }
        }
        return row;
    }
}
