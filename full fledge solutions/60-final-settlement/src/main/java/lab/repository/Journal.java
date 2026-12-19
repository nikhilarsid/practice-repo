package lab.repository;

import lab.model.Movement;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Journal extends JpaRepository<Movement, Long> {
    Optional<Movement> findBySenderAndReference(String sender, String reference);
    List<Movement> findBySenderOrRecipient(String sender, String recipient);
}
