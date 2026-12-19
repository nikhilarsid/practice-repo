# 41 · Amendment total · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Amendment total

Revising a claim from 50 to 80 produces 130. The request carries the complete replacement amount.

**Trace** — Open claims, open M with 50 and amend to 80 twice. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — A replacement amount specifies the final value. Assign it once, then repeat the same edit. The second request must leave the amount at 80.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -44,5 +44,5 @@
                 require(row.state.equals("OPEN"),409,"already filed");
                 require(amount > 0,400,"invalid amendment");
-                row.cents += amount;
+                row.cents = amount;
             }
             case "submit" -> row.state = "FILED";
```

### Remaining invoice

A partial receipt replaces the amount due. Reduce the outstanding total by the collected amount.

**Trace** — Open invoices, create B for 500, collect 120 then try 381. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — Outstanding means the unpaid remainder. Subtract the receipt from the existing amount and keep the record PARTIAL until it reaches zero. With 500 less 120 the next balance is 380.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -47,5 +47,5 @@
             require(action.equals("collect"),400,"unknown action");
             require(amount > 0 && amount <= row.cents,400,"invalid receipt");
-            row.cents = amount;
+            row.cents -= amount;
             row.state = row.cents == 0 ? "PAID" : "PARTIAL";
         }
```

### Empty dispute

Zero-value disputes enter the review queue. Require a strictly positive claim amount.

**Trace** — Open claims, open C01 with 0. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — An input guard rejects invalid drafts before any state change. Zero is nonnegative but cannot represent a positive dispute. Check that rejection creates no record.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        require(amount >= 0,400,"invalid claim");
+        require(amount > 0,400,"invalid claim");
         for (Entry existing : list(user)) {
             require(!existing.label.equalsIgnoreCase(label) || existing.state.equals("WITHDRAWN"),409,"duplicate claim");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
