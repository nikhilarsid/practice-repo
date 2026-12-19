# 04 · Directory refresh · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
