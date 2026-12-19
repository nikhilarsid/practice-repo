# 32 · Extra card · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Closed card

Closed cards can be thawed. Closing is terminal and later actions must return 409.

**Trace** — Open cards, open Travel at 500, close it and try thaw. Refresh after each write.

**Repair in [CardService.java](src/main/java/lab/service/CardService.java)** — A terminal state has no outgoing transitions. Inspect state, which changes on close, instead of the customer’s display label. Apply the check before dispatching any action.

```diff
--- before/CardService.java
+++ after/CardService.java
@@ -37,5 +37,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.label.equals("CLOSED"),409,"closed card");
+        require(!row.state.equals("CLOSED"),409,"closed card");
         switch (action) {
             case "freeze" -> row.state = "FROZEN";
```

### Operator lockout

A staff member can accidentally close their own wallet. Return 409 and preserve the active session.

**Trace** — As Ops try to archive the ops row and refresh the directory.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — The principal is the identity established by authentication. Its name here is a wallet ID. Compare identifiers from the same namespace before changing persistent fields. An email and an ID can describe one person but compare unequal.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -27,5 +27,5 @@
     public Wallet archive(String actor, String id) {
         Wallet wallet = active(id);
-        require(!actor.equals(wallet.email), 409, "cannot archive yourself");
+        require(!actor.equals(id), 409, "cannot archive yourself");
         wallet.archived = true;
         wallet.archivedAt = Instant.now();
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
