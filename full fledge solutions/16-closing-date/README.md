# 16 · Closing date · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Closing date

A payment on the last day is missing from a statement. Include the closing date.

**Trace** — Use January 29 through January 31, 2026. Look for meal.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — An inclusive upper bound includes equality. Because the model stores LocalDate, excluding anything after the end is enough. No midnight conversion is needed.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -24,5 +24,5 @@
         return journal.findBySenderOrRecipient(owner, owner).stream()
             .filter(m -> !m.posted.isBefore(start))
-            .filter(m -> m.posted.isBefore(end))
+            .filter(m -> !m.posted.isAfter(end))
             .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id).reversed())
             .toList();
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

### Credit total

January receipts show only one incoming transfer. Ana should see 900 cents received.

**Trace** — Open Ana’s summary for January 2026 and reconcile received against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — Incoming movements are credits to the selected recipient. Increment the credit accumulator on every incoming row. In January 400 plus 500 must produce 900.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -39,5 +39,5 @@
                 peers.add(row.recipient);
             } else {
-                received = row.cents;
+                received += row.cents;
                 peers.add(row.sender);
             }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
