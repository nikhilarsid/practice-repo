# 02 · Mixed case login · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Directory refresh

Archived wallets remain in the staff list after refresh. Show active records only in ascending ID order.

**Trace** — As Ops open staff/wallets, archive Cy and refresh the directory.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — A derived query is a repository method whose name describes its predicate. Put archived=false and the ordering into the query. A successful DELETE response says nothing about subsequent list selection.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -21,5 +21,5 @@
 
     public List<Wallet> list() {
-        return wallets.findAll();
+        return wallets.findByArchivedFalseOrderById();
     }
 
```

### Operator lockout

A staff member can accidentally close their own wallet. Return 409 and preserve the active session.

**Trace** — As Ops try to archive the ops row and refresh the directory.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — The principal is the identity established by authentication. Its name here is a wallet ID. Compare identifiers from the same namespace before changing persistent fields. An email and an ID can describe one person but compare unequal.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -27,5 +27,5 @@
     public Wallet archive(String actor, String id) {
         Wallet wallet = active(id);
-        require(!actor.equals(wallet.email), 409, "cannot archive yourself");
+        require(!actor.equals(id), 409, "cannot archive yourself");
         wallet.archived = true;
         wallet.archivedAt = Instant.now();
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
