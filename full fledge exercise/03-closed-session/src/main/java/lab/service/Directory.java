package lab.service;

import lab.model.Wallet;
import lab.repository.Wallets;
import lab.exception.Problem;
import static lab.exception.Problem.require;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Directory {
    private final Wallets wallets;
    public Directory(Wallets wallets) { this.wallets = wallets; }

    public Wallet active(String id) {
        return wallets.findById(id).filter(w -> !w.archived)
                .orElseThrow(() -> new Problem(404,"wallet unavailable"));
    }

    public List<Wallet> list() {
        return wallets.findByArchivedFalseOrderById();
    }

    @Transactional(readOnly = true)
    public Wallet archive(String actor, String id) {
        Wallet wallet = active(id);
        require(!actor.equals(id), 409, "cannot archive yourself");
        wallet.archived = true;
        wallet.archivedAt = Instant.now();
        return wallet;
    }
}
