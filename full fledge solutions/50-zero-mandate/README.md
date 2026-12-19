# 50 · Zero mandate · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Zero mandate

A zero-cent standing order can be scheduled. Reject it at creation with 400.

**Trace** — Open orders, schedule 0 to ben. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — A scheduled instruction must already have a valid amount. Require positive cents before saving so the later execution path does not fail on a known bad value.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -32,5 +32,5 @@
         directory.active(label);
         require(!user.equals(label),400,"self order");
-        require(amount >= 0,400,"positive amount required");
+        require(amount > 0,400,"positive amount required");
         return records.insert(user, KIND, label, "ACTIVE", amount);
     }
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

### Mandate amount

Manual execution uses the button’s amount instead of the saved instruction. Transfer exactly the stored amount.

**Trace** — Open orders, schedule 250 to ben, change the input to 10, run and inspect both wallets. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — The saved mandate is the source of truth. An action parameter belongs to the common request format and must not override this agreement. A different supplied amount makes the two paths distinguishable.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -45,5 +45,5 @@
             case "run" -> {
                 require(row.state.equals("ACTIVE"),409,"paused");
-                payments.send(user,new Payments.Order(row.label, amount, UUID.randomUUID().toString()));
+                payments.send(user,new Payments.Order(row.label, row.cents, UUID.randomUUID().toString()));
             }
             default -> throw new Problem(400,"unknown action");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
