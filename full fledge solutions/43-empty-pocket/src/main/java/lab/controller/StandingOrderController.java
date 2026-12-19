package lab.controller;

import lab.service.Records;
import lab.service.StandingOrderService;
import lab.model.Entry;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class StandingOrderController {
    private final StandingOrderService service;
    public StandingOrderController(StandingOrderService service) { this.service = service; }

    @GetMapping
    public List<Entry> list(Principal caller) {
        return service.list(caller.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entry open(Principal caller, @RequestBody Records.Draft draft) {
        return service.create(caller.getName(), draft);
    }

    @PostMapping("/{id}/{action}")
    public Entry update(Principal caller, @PathVariable long id, @PathVariable String action,
                        @RequestParam(defaultValue = "0") long cents) {
        return service.change(caller.getName(), id, action, cents);
    }
}
