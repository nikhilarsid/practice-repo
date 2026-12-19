# 07 · Zero transfer · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Zero transfer

Empty payments create a journal row. Reject zero and negative amounts with 400 without recording anything.

**Trace** — Open payments and submit 0 cents to Ben with reference zero.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — A positive amount excludes zero. Guard before writing either balance or inserting a journal row. Zero leaves balances unchanged and can escape a balance-only test.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -23,5 +23,5 @@
     public Movement send(String actor, Order order) {
         require(order.to() != null && order.reference() != null && !order.reference().isBlank(), 400,"missing fields");
-        require(order.cents() >= 0, 400, "positive amount required");
+        require(order.cents() > 0, 400, "positive amount required");
         require(!actor.equals(order.to()), 400,"same wallet");
         var sender = directory.active(actor);
```

### Conflicting retry

Changing the amount while reusing a payment reference reports success. Accept an identical retry once and return 409 for changed details.

**Trace** — Send 10 cents to ben with reference retry. Repeat, then change the amount to 12 and send again.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — Idempotency means repeating the same request has the same effect as sending it once. Scope the reference to the sender and compare both recipient and amount before returning the previous payment. Never apply a second debit.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -30,5 +30,5 @@
         if (previous.isPresent()) {
             var row = previous.get();
-            require(row.recipient.equals(order.to()) , 409, "reference reused");
+            require(row.recipient.equals(order.to()) && row.cents == order.cents(), 409, "reference reused");
             return row;
         }
```

### Duplicate invoice

Reference matching changes with capitalization. Return 409 for an existing reference in any case.

**Trace** — Open invoices, create Inv7 for 500, then inv7 for 200. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — A business key identifies one invoice within an owner’s collection. Compare the reference ignoring case after trimming. Preserve original spelling in the response.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -32,5 +32,5 @@
         require(amount > 0,400,"positive invoice required");
         for (Entry existing : list(user)) {
-            require(!existing.label.equals(label),409,"duplicate invoice");
+            require(!existing.label.equalsIgnoreCase(label),409,"duplicate invoice");
         }
         return records.insert(user, KIND, label, "DUE", amount);
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
