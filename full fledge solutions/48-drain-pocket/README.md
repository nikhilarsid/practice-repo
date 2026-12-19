# 48 · Drain pocket · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
