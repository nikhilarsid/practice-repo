# 05 · Phantom closure · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Unrelated activity

Ana sees the tea payment between Cy and Ben. Show only movements where the requested wallet is sender or recipient.

**Trace** — Open Ana’s January statement and inspect the sender and recipient of every row.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — An ownership predicate restricts rows before date filtering. Use the same trusted wallet ID on both sides of the OR. Filtering only outgoing payments loses incoming credits. A date range alone cannot establish ownership.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -22,5 +22,5 @@
         LocalDate end = LocalDate.parse(to);
         require(!end.isBefore(start), 400, "reversed range");
-        return journal.findAll().stream()
+        return journal.findBySenderOrRecipient(owner, owner).stream()
             .filter(m -> !m.posted.isBefore(start))
             .filter(m -> !m.posted.isAfter(end))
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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
