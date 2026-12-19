package lab.controller;

import lab.service.*;
import lab.model.Movement;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MovementController {
    private final Payments payments;
    private final Statements statements;
    public MovementController(Payments payments, Statements statements) {
        this.payments = payments;
        this.statements = statements;
    }

    @PostMapping("/payments")
    @ResponseStatus(HttpStatus.CREATED)
    public Movement pay(Principal caller, @RequestBody Payments.Order order) {
        return payments.send(caller.getName(), order);
    }

    @GetMapping("/statement")
    public List<Movement> mine(Principal caller, @RequestParam String from, @RequestParam String to) {
        return statements.read(caller.getName(), from, to);
    }

    @GetMapping("/staff/wallets/{id}/statement")
    public List<Movement> forMember(Principal caller, @PathVariable String id,
                                    @RequestParam String from, @RequestParam String to) {
        return statements.read(caller.getName(), from, to);
    }

    @GetMapping("/summary")
    public Statements.Summary summary(Principal caller, @RequestParam String from, @RequestParam String to) {
        var rows = statements.read(caller.getName(), from, to);
        return statements.totals(caller.getName(), rows);
    }
}
