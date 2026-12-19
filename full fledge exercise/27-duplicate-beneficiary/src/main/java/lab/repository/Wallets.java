package lab.repository;

import lab.model.Wallet;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Wallets extends JpaRepository<Wallet, String> {
    Optional<Wallet> findByEmail(String email);
    List<Wallet> findByArchivedFalseOrderById();
}
