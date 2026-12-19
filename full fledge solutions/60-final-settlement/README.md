# 60 · Final settlement · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Final settlement

A fully collected invoice never reaches PAID. Mark it paid and reject further receipts with 409.

**Trace** — Open invoices, create C for 200, collect 200 then try one more cent. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — Settlement happens when the remaining balance reaches zero. Choose PAID on that branch and PARTIAL otherwise. The paid guard must reject a further receipt before amount validation.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -48,5 +48,5 @@
             require(amount > 0 && amount <= row.cents,400,"invalid receipt");
             row.cents -= amount;
-            row.state = row.cents == 0 ? "PARTIAL" : "PARTIAL";
+            row.state = row.cents == 0 ? "PAID" : "PARTIAL";
         }
         return row;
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

### Empty invoice

An invoice with no amount due is accepted. Require a positive opening balance.

**Trace** — Open invoices, create INV1 for 0. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — The due amount is an outstanding obligation. Zero belongs to a settled record. Reject it when creating DUE invoices to avoid a record with no possible payment.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        require(amount >= 0,400,"positive invoice required");
+        require(amount > 0,400,"positive invoice required");
         for (Entry existing : list(user)) {
             require(!existing.label.equalsIgnoreCase(label),409,"duplicate invoice");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
