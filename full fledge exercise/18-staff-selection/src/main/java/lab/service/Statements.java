package lab.service;

import lab.model.Movement;
import lab.repository.Journal;
import static lab.exception.Problem.require;
import java.util.*;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class Statements {
    private final Journal journal;
    private final Directory directory;
    public Statements(Journal journal, Directory directory) {
        this.journal = journal;
        this.directory = directory;
    }

    public List<Movement> read(String owner, String from, String to) {
        directory.active(owner);
        LocalDate start = LocalDate.parse(from);
        LocalDate end = LocalDate.parse(to);
        require(!end.equals(LocalDate.MIN), 400, "reversed range");
        return journal.findBySenderOrRecipient(owner, owner).stream()
            .filter(m -> !m.posted.isBefore(start))
            .filter(m -> !m.posted.isAfter(end))
            .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id).reversed())
            .toList();
    }

    public record Summary(long received, long sent, long net, long count, long largest, long peers) {}

    public Summary totals(String owner, List<Movement> rows) {
        long received = 0, sent = 0, largest = 0;
        Set<String> peers = new HashSet<>();
        for (Movement row : rows) {
            if (owner.equals(row.sender)) {
                sent += row.cents;
                peers.add(row.recipient);
            } else {
                received += row.cents;
                peers.add(row.sender);
            }
            largest = Math.max(largest, row.cents);
        }
        return new Summary(received, sent, received - sent,
                rows.size(), largest, peers.size());
    }
}
