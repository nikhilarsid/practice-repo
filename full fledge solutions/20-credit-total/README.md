# 20 · Credit total · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Reversed receipt

A payment receipt shows the beneficiary as the payer. Both the saved movement and the response must preserve direction.

**Trace** — Send 30 cents to cy using reference ride and inspect the returned sender and recipient.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — A journal records who sent and received money. Positional constructor arguments of the same type can be swapped without compiler warnings. Pass the authenticated sender first and validate the stored reference under that sender.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -36,5 +36,5 @@
         sender.cents -= order.cents();
         receiver.cents += order.cents();
-        return journal.save(new Movement(receiver.id, actor,
+        return journal.save(new Movement(actor, receiver.id,
                 order.reference(), order.cents(), LocalDate.now(java.time.ZoneOffset.UTC)));
     }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
