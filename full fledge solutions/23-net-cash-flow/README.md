# 23 · Net cash flow · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Net cash flow

Net cash flow is positive in a month with more spending than receipts. Use received minus sent.

**Trace** — Open Ana’s summary for January 2026 and reconcile net against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — Net flow measures signed change. Credits increase funds and debits decrease them. For Ana the expected change is 900 minus 1500, or negative 600.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -44,5 +44,5 @@
             largest = Math.max(largest, row.cents);
         }
-        return new Summary(received, sent, sent - received,
+        return new Summary(received, sent, received - sent,
                 rows.size(), largest, peers.size());
     }
```

### Lost credit

A deposit replaces the receiver’s prior funds. Preserve the combined balance of both wallets.

**Trace** — Send 350 cents to ben. Switch to Ben and click Refresh on payments to check the wallet.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — Conservation means the sum of balances stays constant. A credit is an increment to existing funds. Check a receiver with a nonzero starting balance to distinguish addition from assignment.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -35,5 +35,5 @@
         require(sender.cents >= order.cents(), 409, "insufficient balance");
         sender.cents -= order.cents();
-        receiver.cents = order.cents();
+        receiver.cents += order.cents();
         return journal.save(new Movement(actor, receiver.id,
                 order.reference(), order.cents(), LocalDate.now(java.time.ZoneOffset.UTC)));
```

### Debit total

January spending shows only one debit. Ana’s two debits should sum to 1500 cents.

**Trace** — Open Ana’s summary for January 2026 and reconcile sent against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — An accumulator retains the previous total. Add each debit into sent instead of replacing earlier rows. Test two different amounts so neither row alone can pass.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -36,5 +36,5 @@
         for (Movement row : rows) {
             if (owner.equals(row.sender)) {
-                sent = row.cents;
+                sent += row.cents;
                 peers.add(row.recipient);
             } else {
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
