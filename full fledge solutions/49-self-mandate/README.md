# 49 · Self mandate · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Self mandate

A standing order can target the owner. Reject self-directed instructions at creation with 400.

**Trace** — Open orders, schedule 20 to ana. Refresh after each write.

**Repair in [StandingOrderService.java](src/main/java/lab/service/StandingOrderService.java)** — A mandate is an instruction for a later payment. Validate its destination when it is saved. Deferring this until execution leaves a permanently unusable instruction.

```diff
--- before/StandingOrderService.java
+++ after/StandingOrderService.java
@@ -31,5 +31,5 @@
         long amount = form.cents();
         directory.active(label);
-        require(!label.isBlank(),400,"self order");
+        require(!user.equals(label),400,"self order");
         require(amount > 0,400,"positive amount required");
         return records.insert(user, KIND, label, "ACTIVE", amount);
```

### Circular payment

A member can transfer to themselves. Reject matching sender and recipient IDs with 400.

**Trace** — Pay ana from Ana’s wallet with reference self and 20 cents.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — The reference identifies a request, not a wallet. Compare the authenticated sender with the destination. Crediting and debiting the same managed object can hide the invalid operation in the final balance.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -24,5 +24,5 @@
         require(order.to() != null && order.reference() != null && !order.reference().isBlank(), 400,"missing fields");
         require(order.cents() > 0, 400, "positive amount required");
-        require(!actor.equals(order.reference()), 400,"same wallet");
+        require(!actor.equals(order.to()), 400,"same wallet");
         var sender = directory.active(actor);
         var receiver = directory.active(order.to());
```

### Payee spelling

Adding BEN fails although Ben exists. Normalize the wallet ID before lookup and storage.

**Trace** — Open payees, save BEN. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — Canonicalization chooses one spelling for equivalent IDs. Lowercase after trimming before resolving the destination. Reuse that same value for duplicate checks and persistence.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        label = label;
+        label = label.toLowerCase(Locale.ROOT);
         directory.active(label);
         require(!label.equals(user), 400, "self payee");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
