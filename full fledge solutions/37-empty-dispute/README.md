# 37 · Empty dispute · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Empty dispute

Zero-value disputes enter the review queue. Require a strictly positive claim amount.

**Trace** — Open claims, open C01 with 0. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — An input guard rejects invalid drafts before any state change. Zero is nonnegative but cannot represent a positive dispute. Check that rejection creates no record.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        require(amount >= 0,400,"invalid claim");
+        require(amount > 0,400,"invalid claim");
         for (Entry existing : list(user)) {
             require(!existing.label.equalsIgnoreCase(label) || existing.state.equals("WITHDRAWN"),409,"duplicate claim");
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

### Repeated dispute

A duplicate open claim is accepted. Only a withdrawn claim frees its reference for reuse.

**Trace** — Open claims, open A with 80, try a with 30, then withdraw the first row and retry. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — A reference identifies one live claim per owner. Permit a matching reference only when the previous row was withdrawn. Test rejection and reuse in the same sequence.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -32,5 +32,5 @@
         require(amount > 0,400,"invalid claim");
         for (Entry existing : list(user)) {
-            require(!existing.label.equalsIgnoreCase(label) || existing.state.equals("OPEN"),409,"duplicate claim");
+            require(!existing.label.equalsIgnoreCase(label) || existing.state.equals("WITHDRAWN"),409,"duplicate claim");
         }
         return records.insert(user, KIND, label, "OPEN", amount);
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
