# 51 · Cancelled mandate · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Cancelled mandate

Cancel followed by resume reactivates an order. All post-cancellation actions must return 409.

**Trace** — Open orders, schedule 10 to ben, cancel and resume. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — Cancellation is permanent while pause is reversible. Guard the action switch using CANCELLED, the actual value persisted by cancel. An unused state name never blocks a request.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -38,5 +38,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.state.equals("CLOSED"),409,"cancelled");
+        require(!row.state.equals("CANCELLED"),409,"cancelled");
         switch (action) {
             case "pause" -> row.state = "PAUSED";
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

### Resume mandate

Resuming a paused order does not restore ACTIVE. Persist the state across reloads.

**Trace** — Open orders, schedule 10 to cy, pause and resume. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — Resume should reverse pause. Change the stored state before returning and read the list in a separate request to confirm the transition committed.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -41,5 +41,5 @@
         switch (action) {
             case "pause" -> row.state = "PAUSED";
-            case "resume" -> row.state = "PAUSED";
+            case "resume" -> row.state = "ACTIVE";
             case "cancel" -> row.state = "CANCELLED";
             case "run" -> {
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
