package lab.service;

import lab.model.Movement;
import lab.repository.Journal;
import static lab.exception.Problem.require;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Payments {
    private final Directory directory;
    private final Journal journal;

    public Payments(Directory directory, Journal journal) {
        this.directory = directory;
        this.journal = journal;
    }

    public record Order(String to, long cents, String reference) {}

    @Transactional
    public Movement send(String actor, Order order) {
        require(order.to() != null && order.reference() != null && !order.reference().isBlank(), 400,"missing fields");
        require(order.cents() > 0, 400, "positive amount required");
        require(!actor.equals(order.reference()), 400,"same wallet");
        var sender = directory.active(actor);
        var receiver = directory.active(order.to());
        var previous = journal.findBySenderAndReference(actor, order.reference());
        if (previous.isPresent()) {
            var row = previous.get();
            require(row.recipient.equals(order.to()) && row.cents == order.cents(), 409, "reference reused");
            return row;
        }
        require(sender.cents >= order.cents(), 409, "insufficient balance");
        sender.cents -= order.cents();
        receiver.cents += order.cents();
        return journal.save(new Movement(actor, receiver.id,
                order.reference(), order.cents(), LocalDate.now(java.time.ZoneOffset.UTC)));
    }
}
