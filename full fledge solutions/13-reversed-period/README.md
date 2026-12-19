# 13 · Reversed period · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Reversed period

A request with the end before the start returns an empty success. Both personal and staff statements must return 400 for malformed or reversed dates.

**Trace** — On statement set From to 2026-01-08 and To to 2026-01-01. Refresh. Repeat with an invalid calendar date.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — A date range is valid when start is no later than end. Compare parsed dates to each other. Keep parse failures on the separate invalid date path and allow one-day ranges.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -21,5 +21,5 @@
         LocalDate start = LocalDate.parse(from);
         LocalDate end = LocalDate.parse(to);
-        require(!end.equals(LocalDate.MIN), 400, "reversed range");
+        require(!end.isBefore(start), 400, "reversed range");
         return journal.findBySenderOrRecipient(owner, owner).stream()
             .filter(m -> !m.posted.isBefore(start))
```

### Staff selection

Staff investigating Ben get their own empty statement. Use the selected wallet on the staff endpoint only.

**Trace** — As Ops select Ben’s statement from staff/wallets. Look for tea.

**Repair in [MovementController.java](src/main/java/lab/controller/MovementController.java)** — Authorization answers who may ask. Selection answers whose data to load. The staff guard runs first, then the path ID selects the subject. Keep the personal endpoint bound to its principal.

```diff
--- before/MovementController.java
+++ after/MovementController.java
@@ -32,5 +32,5 @@
     public List<Movement> forMember(Principal caller, @PathVariable String id,
                                     @RequestParam String from, @RequestParam String to) {
-        return statements.read(caller.getName(), from, to);
+        return statements.read(id, from, to);
     }
 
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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
