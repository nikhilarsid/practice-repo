package lab.controller;

import lab.repository.Wallets;
import lab.exception.Problem;
import static lab.exception.Problem.require;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.time.Instant;

@RestController
public class SessionController {
    private final Wallets wallets;
    private final BCryptPasswordEncoder passwords;
    private final JwtEncoder encoder;

    public SessionController(Wallets wallets, BCryptPasswordEncoder passwords, JwtEncoder encoder) {
        this.wallets = wallets;
        this.passwords = passwords;
        this.encoder = encoder;
    }

    public record Login(String email, String password) {}

    @PostMapping("/api/session")
    public Map<String,String> login(@RequestBody Login form) {
        require(form.email() != null && form.password() != null, 400, "missing credentials");
        String email = form.email().strip().toLowerCase(Locale.ROOT);
        var wallet = wallets.findByEmail(email).orElseThrow(() -> new Problem(401, "bad login"));
        require(!wallet.archived && passwords.matches(form.password(), wallet.passwordHash), 401, "bad login");
        var now = Instant.now();
        var claims = JwtClaimsSet.builder().subject(wallet.id).issuedAt(now)
                .expiresAt(now.plusSeconds(3600)).claim("scope", wallet.role).build();
        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return Map.of("token", token, "type", "Bearer", "role", wallet.role);
    }
}
