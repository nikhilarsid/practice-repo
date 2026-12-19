# 39 · Withdrawn claim · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Withdrawn claim

A withdrawn claim can still be filed. Reject all further actions with 409.

**Trace** — Open claims, open R with 90, withdraw it and submit. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — WITHDRAWN is the terminal state written by this workflow. Checking an unused CLOSED value leaves the guard ineffective. Compare to the state the withdrawal actually stores.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -39,5 +39,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.state.equals("CLOSED"),409,"withdrawn");
+        require(!row.state.equals("WITHDRAWN"),409,"withdrawn");
         switch (action) {
             case "amend" -> {
```

### Closed session

A former member can sign back in after a staff closure. Reject a fresh login with 401 and keep other users active.

**Trace** — As Ops archive Cy, sign out and try to log in as Cy.

**Repair in [SessionController.java](src/main/java/lab/controller/SessionController.java)** — Soft deletion retains the row. Checking a password alone therefore accepts closed identities. Check the stored archive flag before issuing a new token and keep the same generic failure message.

```diff
--- before/SessionController.java
+++ after/SessionController.java
@@ -30,5 +30,5 @@
         String email = form.email().strip().toLowerCase(Locale.ROOT);
         var wallet = wallets.findByEmail(email).orElseThrow(() -> new Problem(401, "bad login"));
-        require(passwords.matches(form.password(), wallet.passwordHash), 401, "bad login");
+        require(!wallet.archived && passwords.matches(form.password(), wallet.passwordHash), 401, "bad login");
         var now = Instant.now();
         var claims = JwtClaimsSet.builder().subject(wallet.id).issuedAt(now)
```

### Filing status

Submitting a draft leaves it OPEN after a reload. The recorded state must become FILED.

**Trace** — Open claims, open Ticket with 300 and submit. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — Submission changes the phase from an editable draft to a filed record. Set FILED on the managed entity. Read the collection after commit rather than trusting the submission response.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -46,5 +46,5 @@
                 row.cents = amount;
             }
-            case "submit" -> row.state = "OPEN";
+            case "submit" -> row.state = "FILED";
             case "withdraw" -> row.state = "WITHDRAWN";
             default -> throw new Problem(400,"unknown action");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
