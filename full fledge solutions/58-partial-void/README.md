# 58 · Partial void · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Partial void

An invoice can be voided after part of it has been collected. Only DUE invoices can be voided.

**Trace** — Open invoices, create P for 90, collect 20 and try void. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — A partial receipt leaves a payment history that must be reconciled. Requiring DUE prevents invalidating an invoice after a payment. A check for PAID alone misses partial receipts.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -42,5 +42,5 @@
         require(!row.state.equals("PAID"),409,"settled");
         if (action.equals("void")) {
-            require(!row.state.equals("PAID"),409,"partial settlement");
+            require(row.state.equals("DUE"),409,"partial settlement");
             row.state = "VOID";
         } else {
```

### Operator lockout

A staff member can accidentally close their own wallet. Return 409 and preserve the active session.

**Trace** — As Ops try to archive the ops row and refresh the directory.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — The principal is the identity established by authentication. Its name here is a wallet ID. Compare identifiers from the same namespace before changing persistent fields. An email and an ID can describe one person but compare unequal.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -27,5 +27,5 @@
     public Wallet archive(String actor, String id) {
         Wallet wallet = active(id);
-        require(!actor.equals(wallet.email), 409, "cannot archive yourself");
+        require(!actor.equals(id), 409, "cannot archive yourself");
         wallet.archived = true;
         wallet.archivedAt = Instant.now();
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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
