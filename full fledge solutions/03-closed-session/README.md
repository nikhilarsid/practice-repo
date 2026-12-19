# 03 · Closed session · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Phantom closure

The closure response looks correct but a fresh lookup still finds the wallet. Keep the row, flag and timestamp, and make active detail return 404.

**Trace** — As Ops archive Cy. Refresh and check whether GET /api/staff/wallets/cy still succeeds.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — Dirty checking writes changes made to a managed entity at transaction commit. A read-only transaction can skip that work. Use a writable transaction and confirm both the retained database row and the new API response.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -24,5 +24,5 @@
     }
 
-    @Transactional(readOnly = true)
+    @Transactional
     public Wallet archive(String actor, String id) {
         Wallet wallet = active(id);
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
