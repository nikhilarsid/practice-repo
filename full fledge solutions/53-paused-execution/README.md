# 53 · Paused execution · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Paused execution

A paused instruction still executes. Return 409 without moving funds.

**Trace** — Open orders, schedule 70 to ben, pause and run. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — An execution guard must require ACTIVE. Excluding only cancelled orders allows paused instructions to reach the payments service. Check the wallet after rejection.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -44,5 +44,5 @@
             case "cancel" -> row.state = "CANCELLED";
             case "run" -> {
-                require(!row.state.equals("CANCELLED"),409,"paused");
+                require(row.state.equals("ACTIVE"),409,"paused");
                 payments.send(user,new Payments.Order(row.label, row.cents, UUID.randomUUID().toString()));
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

### Cancelled mandate

Cancel followed by resume reactivates an order. All post-cancellation actions must return 409.

**Trace** — Open orders, schedule 10 to ben, cancel and resume. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — Cancellation is permanent while pause is reversible. Guard the action switch using CANCELLED, the actual value persisted by cancel. An unused state name never blocks a request.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -38,5 +38,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.state.equals("CLOSED"),409,"cancelled");
+        require(!row.state.equals("CANCELLED"),409,"cancelled");
         switch (action) {
             case "pause" -> row.state = "PAUSED";
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
