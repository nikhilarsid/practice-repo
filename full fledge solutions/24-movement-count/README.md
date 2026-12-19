# 24 · Movement count · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Movement count

Multiple payments to one person count as one transaction. Count movements independently of contact count.

**Trace** — Open Ana’s summary for January 2026 and reconcile count against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — Cardinality is the size of a collection. Count the filtered journal rows for transactions and reserve the deduplicated set for contacts. Four movements can involve one other wallet.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -45,5 +45,5 @@
         }
         return new Summary(received, sent, received - sent,
-                peers.size(), largest, peers.size());
+                rows.size(), largest, peers.size());
     }
 }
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
