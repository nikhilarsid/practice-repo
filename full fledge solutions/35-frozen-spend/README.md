# 35 · Frozen spend · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Frozen spend

Frozen cards accept new spending. Refuse a charge with 409 and preserve the wallet balance.

**Trace** — Open cards, open Fuel at 800, freeze it and charge 100. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — An allowlist explicitly names the state that permits a charge. Merely excluding CLOSED still admits FROZEN. Check READY before either debit.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -43,5 +43,5 @@
             case "close" -> row.state = "CLOSED";
             case "charge" -> {
-                require(!row.state.equals("CLOSED"),409,"frozen card");
+                require(row.state.equals("READY"),409,"frozen card");
                 require(amount > 0 && amount <= row.cents,400,"card limit");
                 Wallet wallet = directory.active(user);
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

### Thaw card

A frozen card remains frozen after thawing. Persist READY and allow the next valid charge.

**Trace** — Open cards, open Transit at 300, freeze, thaw and charge 10. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — Thaw is the inverse of freeze. Restore READY, then exercise a charge to verify the state actually enables the next operation.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -40,5 +40,5 @@
         switch (action) {
             case "freeze" -> row.state = "FROZEN";
-            case "thaw" -> row.state = "FROZEN";
+            case "thaw" -> row.state = "READY";
             case "close" -> row.state = "CLOSED";
             case "charge" -> {
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
