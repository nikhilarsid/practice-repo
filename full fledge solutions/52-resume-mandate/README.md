# 52 · Resume mandate · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Paused execution

A paused instruction still executes. Return 409 without moving funds.

**Trace** — Open orders, schedule 70 to ben, pause and run. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — An execution guard must require ACTIVE. Excluding only cancelled orders allows paused instructions to reach the payments service. Check the wallet after rejection.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -44,5 +44,5 @@
             case "cancel" -> row.state = "CANCELLED";
             case "run" -> {
-                require(!row.state.equals("CANCELLED"),409,"paused");
+                require(row.state.equals("ACTIVE"),409,"paused");
                 payments.send(user,new Payments.Order(row.label, row.cents, UUID.randomUUID().toString()));
             }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
