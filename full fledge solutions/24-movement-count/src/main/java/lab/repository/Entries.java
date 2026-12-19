package lab.repository;

import lab.model.Entry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface Entries extends JpaRepository<Entry,Long> {
    List<Entry> findByOwnerAndKindOrderById(String owner, String kind);
}
