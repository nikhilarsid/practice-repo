# 40 · Filed edits · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Filed edits

The amount of a filed claim can still be edited. Allow amendments only during OPEN.

**Trace** — Open claims, open F with 50, submit it and try an amendment to 80. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — The editable phase ends at submission. An exclusion for withdrawn records still allows filed records. Require OPEN before mutating the amount and verify the original amount survives.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -42,5 +42,5 @@
         switch (action) {
             case "amend" -> {
-                require(!row.state.equals("WITHDRAWN"),409,"already filed");
+                require(row.state.equals("OPEN"),409,"already filed");
                 require(amount > 0,400,"invalid amendment");
                 row.cents = amount;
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

### Amendment total

Revising a claim from 50 to 80 produces 130. The request carries the complete replacement amount.

**Trace** — Open claims, open M with 50 and amend to 80 twice. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — A replacement amount specifies the final value. Assign it once, then repeat the same edit. The second request must leave the amount at 80.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -44,5 +44,5 @@
                 require(row.state.equals("OPEN"),409,"already filed");
                 require(amount > 0,400,"invalid amendment");
-                row.cents += amount;
+                row.cents = amount;
             }
             case "submit" -> row.state = "FILED";
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
