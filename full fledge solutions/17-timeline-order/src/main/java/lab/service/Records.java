package lab.service;

import lab.exception.Problem;
import lab.model.Entry;
import lab.repository.Entries;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class Records {
    private final Directory directory;
    private final Entries entries;

    public Records(Directory directory, Entries entries) {
        this.directory = directory;
        this.entries = entries;
    }

    public List<Entry> list(String actor, String kind) {
        directory.active(actor);
        return entries.findByOwnerAndKindOrderById(actor, kind);
    }

    public Entry get(String actor, String kind, long id) {
        directory.active(actor);
        return entries.findById(id).filter(e -> e.owner.equals(actor) && e.kind.equals(kind))
                .orElseThrow(() -> new Problem(404, "record unavailable"));
    }

    public Entry insert(String actor, String kind, String label, String state, long cents) {
        directory.active(actor);
        return entries.save(new Entry(actor, kind, label, state, cents));
    }

    public record Draft(String label, long cents) {}
}
