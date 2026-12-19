# 11 · Lost credit · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Payee spending

Two payments to the same payee show only the last amount. Display the lifetime amount paid through that entry.

**Trace** — Open payees, save ben, then pay 30 and 40. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — A lifetime total is cumulative. Add each successful payment after the transfer succeeds inside the same transaction. Check the wallet separately because it can be correct while the contact total is wrong.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -47,5 +47,5 @@
             case "pay" -> {
                 payments.send(user, new Payments.Order(row.label, amount, UUID.randomUUID().toString()));
-                row.cents = amount;
+                row.cents += amount;
             }
             default -> throw new Problem(400,"unknown action");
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
