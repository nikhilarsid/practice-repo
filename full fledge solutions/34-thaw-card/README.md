# 34 · Thaw card · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Thaw card

A frozen card remains frozen after thawing. Persist READY and allow the next valid charge.

**Trace** — Open cards, open Transit at 300, freeze, thaw and charge 10. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — Thaw is the inverse of freeze. Restore READY, then exercise a charge to verify the state actually enables the next operation.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -40,5 +40,5 @@
         switch (action) {
             case "freeze" -> row.state = "FROZEN";
-            case "thaw" -> row.state = "FROZEN";
+            case "thaw" -> row.state = "READY";
             case "close" -> row.state = "CLOSED";
             case "charge" -> {
```

### Mixed case login

A saved uppercase email fails to sign in. Treat email case and outer spaces as insignificant.

**Trace** — Sign out. Replace the email with ANA@lab.test and sign back in using the demo password.

**Repair in [SessionController.java](src/main/java/lab/controller/SessionController.java)** — Normalization makes equivalent inputs identical. Strip spaces and use a locale-independent lowercase conversion before querying stored email. Keep password bytes untouched.

```diff
--- before/SessionController.java
+++ after/SessionController.java
@@ -28,5 +28,5 @@
     public Map<String,String> login(@RequestBody Login form) {
         require(form.email() != null && form.password() != null, 400, "missing credentials");
-        String email = form.email().strip();
+        String email = form.email().strip().toLowerCase(Locale.ROOT);
         var wallet = wallets.findByEmail(email).orElseThrow(() -> new Problem(401, "bad login"));
         require(!wallet.archived && passwords.matches(form.password(), wallet.passwordHash), 401, "bad login");
```

### Card allowance

After a charge the remaining limit equals the amount spent. Deduct from the previous allowance.

**Trace** — Open cards, open Daily at 700 and charge 100. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — An allowance is the amount still available. Subtract the same debit from both the wallet and the allowance. With a 700 limit and a 100 charge, the card must retain 600.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -48,5 +48,5 @@
                 require(wallet.cents >= amount,409,"insufficient balance");
                 wallet.cents -= amount;
-                row.cents = amount;
+                row.cents -= amount;
             }
             default -> throw new Problem(400,"unknown action");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
