package lab.config;

import lab.model.*;
import lab.repository.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Component
public class SampleData implements CommandLineRunner {
    private final Wallets wallets;
    private final Journal journal;
    private final Entries entries;
    private final BCryptPasswordEncoder encoder;

    public SampleData(Wallets wallets, Journal journal, Entries entries, BCryptPasswordEncoder encoder) {
        this.wallets = wallets;
        this.journal = journal;
        this.entries = entries;
        this.encoder = encoder;
    }

    @Override @Transactional
    public void run(String... args) {
        String hash = encoder.encode("harbor-demo");
        for (String key : List.of("ana","ben","cy","ops")) {
            wallets.save(new Wallet(key, key+"@lab.test", hash, key.equals("ops") ? "STAFF" : "MEMBER", 10000));
        }
        journal.save(new Movement("ana","ben","rent",1200,LocalDate.parse("2026-01-01")));
        journal.save(new Movement("cy","ben","tea",700,LocalDate.parse("2026-01-06")));
        journal.save(new Movement("ana","ben","book",300,LocalDate.parse("2026-01-10")));
        journal.save(new Movement("ben","ana","taxi",400,LocalDate.parse("2026-01-20")));
        journal.save(new Movement("ben","ana","meal",500,LocalDate.parse("2026-01-31")));
        entries.save(new Entry("ben","payees","cy","ACTIVE",0));
    }
}
