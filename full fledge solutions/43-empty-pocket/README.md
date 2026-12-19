# 43 · Empty pocket · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Empty pocket

A new savings pocket requires an initial deposit. Permit zero at creation while continuing to reject negatives.

**Trace** — Open pockets, open Trip with 0, then try Debt with −1. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — An opening balance may be zero even though later deposits must be positive. Change only the creation guard. Keep debit validation separate from the opening rule.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -31,5 +31,5 @@
         long amount = form.cents();
         Wallet account = directory.active(user);
-        require(amount > 0,400,"negative deposit");
+        require(amount >= 0,400,"negative deposit");
         require(amount <= account.cents,409,"insufficient balance");
         account.cents -= amount;
```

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

### Opening deposit

Opening a funded pocket increases available money. Move the initial funds out of the wallet.

**Trace** — Open pockets, open Rent with 200 and check the wallet via payments. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — An internal transfer conserves total funds. Subtract the opening amount from available funds in the same transaction that inserts the pocket. For 200 the main wallet must retain 9800.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -33,5 +33,5 @@
         require(amount >= 0,400,"negative deposit");
         require(amount <= account.cents,409,"insufficient balance");
-        account.cents += amount;
+        account.cents -= amount;
         return records.insert(user, KIND, label, "OPEN", amount);
     }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
