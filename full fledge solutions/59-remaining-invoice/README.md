# 59 · Remaining invoice · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
