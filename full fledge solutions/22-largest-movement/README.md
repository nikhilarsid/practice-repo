# 22 · Largest movement · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Largest movement

The peak transaction tile stays at zero. Return the greatest positive movement or zero for an empty window.

**Trace** — Open Ana’s summary for January 2026 and reconcile largest against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — A running maximum keeps the larger of its previous value and each amount. A minimum starting at zero will never change on positive rows.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -42,5 +42,5 @@
                 peers.add(row.sender);
             }
-            largest = Math.min(largest, row.cents);
+            largest = Math.max(largest, row.cents);
         }
         return new Summary(received, sent, received - sent,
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

### Last cent

A member with the exact available amount cannot pay. Allow spending the entire balance, then reject further spending.

**Trace** — Send 10000 cents to ben, then send 1 cent to cy with a new reference.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — An overdraft occurs below zero. A strict greater-than comparison reserves a cent without a business rule. Include equality and check the next request using the committed balance.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -33,5 +33,5 @@
             return row;
         }
-        require(sender.cents > order.cents(), 409, "insufficient balance");
+        require(sender.cents >= order.cents(), 409, "insufficient balance");
         sender.cents -= order.cents();
         receiver.cents += order.cents();
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
