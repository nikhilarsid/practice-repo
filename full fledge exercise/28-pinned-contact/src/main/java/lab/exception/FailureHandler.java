package lab.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.*;
import java.util.Map;
import java.time.DateTimeException;

@RestControllerAdvice
public class FailureHandler {
    @ExceptionHandler(Problem.class)
    ResponseEntity<?> domain(Problem e) {
        return ResponseEntity.status(e.status).body(Map.of("error", e.getMessage()));
    }
    @ExceptionHandler(DateTimeException.class)
    ResponseEntity<?> dates() {
        return ResponseEntity.badRequest().body(Map.of("error", "invalid date"));
    }
    @ExceptionHandler({OptimisticLockingFailureException.class, DataIntegrityViolationException.class})
    ResponseEntity<?> conflict() {
        return ResponseEntity.status(409).body(Map.of("error", "concurrent update"));
    }
}
