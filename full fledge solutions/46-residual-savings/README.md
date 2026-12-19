# 46 · Residual savings · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Residual savings

Closing refunds the wallet but the pocket still reports a balance. Set the closed pocket to zero.

**Trace** — Open pockets, open Books with 150, close and check the remaining amount. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — Refunding moves value between two balances. Add the existing amount to the wallet before clearing the pocket. The order matters because clearing it first loses the refund.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -43,5 +43,5 @@
         if (action.equals("close")) {
             account.cents += row.cents;
-            row.cents = row.cents;
+            row.cents = 0;
             row.state = "CLOSED";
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
