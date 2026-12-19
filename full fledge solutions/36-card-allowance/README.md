# 36 · Card allowance · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Card allowance

After a charge the remaining limit equals the amount spent. Deduct from the previous allowance.

**Trace** — Open cards, open Daily at 700 and charge 100. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — An allowance is the amount still available. Subtract the same debit from both the wallet and the allowance. With a 700 limit and a 100 charge, the card must retain 600.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -48,5 +48,5 @@
                 require(wallet.cents >= amount,409,"insufficient balance");
                 wallet.cents -= amount;
-                row.cents = amount;
+                row.cents -= amount;
             }
             default -> throw new Problem(400,"unknown action");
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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
