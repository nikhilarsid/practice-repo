package lab.controller;

import lab.model.Wallet;
import lab.service.Directory;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WalletController {
    private final Directory directory;
    public WalletController(Directory directory) { this.directory = directory; }

    @GetMapping("/me")
    public Wallet me(Principal caller) { return directory.active(caller.getName()); }

    @GetMapping("/staff/wallets")
    public List<Wallet> all() { return directory.list(); }

    @GetMapping("/staff/wallets/{id}")
    public Wallet details(@PathVariable String id) { return directory.active(id); }

    @DeleteMapping("/staff/wallets/{id}")
    public Wallet close(Principal caller, @PathVariable String id) {
        return directory.archive(caller.getName(), id);
    }
}
