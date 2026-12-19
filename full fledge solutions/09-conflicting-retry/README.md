# 09 · Conflicting retry · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Conflicting retry

Changing the amount while reusing a payment reference reports success. Accept an identical retry once and return 409 for changed details.

**Trace** — Send 10 cents to ben with reference retry. Repeat, then change the amount to 12 and send again.

**Repair in [Payments.java](src/main/java/lab/service/Payments.java)** — Idempotency means repeating the same request has the same effect as sending it once. Scope the reference to the sender and compare both recipient and amount before returning the previous payment. Never apply a second debit.

```diff
--- before/Payments.java
+++ after/Payments.java
@@ -30,5 +30,5 @@
         if (previous.isPresent()) {
             var row = previous.get();
-            require(row.recipient.equals(order.to()) , 409, "reference reused");
+            require(row.recipient.equals(order.to()) && row.cents == order.cents(), 409, "reference reused");
             return row;
         }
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

### Duplicate beneficiary

A repeat beneficiary appears twice after users resubmit the form. Reject a second active entry for the same destination with 409.

**Trace** — Open payees, save ben twice. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — Uniqueness here is per owner and normalized recipient. Comparing a state name misses repeated labels. Check only current entries so removed beneficiaries can be added again.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -34,5 +34,5 @@
         require(!label.equals(user), 400, "self payee");
         for (Entry existing : list(user)) {
-            require(!existing.state.equals("PENDING"),409,"duplicate payee");
+            require(!existing.label.equals(label),409,"duplicate payee");
         }
         return records.insert(user, KIND, label, "ACTIVE", 0);
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
