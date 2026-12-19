# 47 · Add savings · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Add savings

Depositing into an existing pocket erases the opening amount. Accumulate all successful deposits.

**Trace** — Open pockets, open Gym with 60 and add 20. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — A deposit is an increment. Subtract from the wallet and add to the current pocket value in one transaction. Check the persisted value with a nonzero opening deposit.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -50,5 +50,5 @@
                 require(amount <= account.cents,409,"insufficient balance");
                 account.cents -= amount;
-                row.cents = amount;
+                row.cents += amount;
             } else {
                 require(action.equals("withdraw"),400,"unknown action");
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

### Drain pocket

Withdrawing the full pocket balance is rejected. Permit equality and keep the pocket open at zero.

**Trace** — Open pockets, open Trip with 80, withdraw 80 then try another 1. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — A withdrawal may leave zero funds. Use an inclusive comparison and then test a further withdrawal to distinguish equality from an overdraft.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -53,5 +53,5 @@
             } else {
                 require(action.equals("withdraw"),400,"unknown action");
-                require(amount < row.cents,409,"insufficient funds");
+                require(amount <= row.cents,409,"insufficient funds");
                 row.cents -= amount;
                 account.cents += amount;
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
