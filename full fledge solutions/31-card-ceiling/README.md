# 31 · Card ceiling · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Card ceiling

Issuing a card at the advertised cap fails. Accept limits from 1 through 5000 cents.

**Trace** — Open cards, create Travel with a 5000 limit, then try 5001. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — The ceiling is inclusive. Accept equality at 5000 and reject 5001 to prove the cap still exists.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        require(amount > 0 && amount < 5000,400,"invalid card limit");
+        require(amount > 0 && amount <= 5000,400,"invalid card limit");
         require(list(user).stream().filter(e -> !e.state.equals("CLOSED")).count() < 2,409,"card cap");
         return records.insert(user, KIND, label, "READY", amount);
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

### Extra card

A third active card can be issued. Return 409 once two nonclosed cards exist.

**Trace** — Open cards, create three cards at 100 cents each. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — A pre-insert count excludes the pending row. Require fewer than two existing records so the new total stays at most two. Ignore closed cards when counting.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -31,5 +31,5 @@
         long amount = form.cents();
         require(amount > 0 && amount <= 5000,400,"invalid card limit");
-        require(list(user).stream().filter(e -> !e.state.equals("CLOSED")).count() <= 2,409,"card cap");
+        require(list(user).stream().filter(e -> !e.state.equals("CLOSED")).count() < 2,409,"card cap");
         return records.insert(user, KIND, label, "READY", amount);
     }
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
