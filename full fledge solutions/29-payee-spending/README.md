# 29 · Payee spending · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Reversed receipt

A payment receipt shows the beneficiary as the payer. Both the saved movement and the response must preserve direction.

**Trace** — Send 30 cents to cy using reference ride and inspect the returned sender and recipient.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — A journal records who sent and received money. Positional constructor arguments of the same type can be swapped without compiler warnings. Pass the authenticated sender first and validate the stored reference under that sender.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -36,5 +36,5 @@
         sender.cents -= order.cents();
         receiver.cents += order.cents();
-        return journal.save(new Movement(receiver.id, actor,
+        return journal.save(new Movement(actor, receiver.id,
                 order.reference(), order.cents(), LocalDate.now(java.time.ZoneOffset.UTC)));
     }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
