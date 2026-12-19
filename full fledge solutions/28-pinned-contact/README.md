# 28 · Pinned contact · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Pinned contact

Marking a saved payee as a favorite does not survive refresh. Persist FAVORITE.

**Trace** — Open payees, save ben and click favorite. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — A state transition must change the managed record. Reassigning ACTIVE simply repeats the starting state. Read the list again so a cosmetic response cannot satisfy the check.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -43,5 +43,5 @@
         require(!row.state.equals("REMOVED"),409,"removed payee");
         switch (action) {
-            case "favorite" -> row.state = "ACTIVE";
+            case "favorite" -> row.state = "FAVORITE";
             case "remove" -> row.state = "REMOVED";
             case "pay" -> {
```

### Payee spelling

Adding BEN fails although Ben exists. Normalize the wallet ID before lookup and storage.

**Trace** — Open payees, save BEN. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — Canonicalization chooses one spelling for equivalent IDs. Lowercase after trimming before resolving the destination. Reuse that same value for duplicate checks and persistence.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        label = label;
+        label = label.toLowerCase(Locale.ROOT);
         directory.active(label);
         require(!label.equals(user), 400, "self payee");
```

### Timeline order

The oldest rows appear first. Sort by date descending then by movement ID descending.

**Trace** — Use January 8 through January 25, 2026. Compare the taxi and book rows.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — A tie-breaker makes order deterministic when dates match. Reverse the entire chained comparator so both date and ID descend. Include two different dates in the test.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -25,5 +25,5 @@
             .filter(m -> !m.posted.isBefore(start))
             .filter(m -> !m.posted.isAfter(end))
-            .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id))
+            .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id).reversed())
             .toList();
     }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
