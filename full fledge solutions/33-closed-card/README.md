# 33 · Closed card · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Directory refresh

Archived wallets remain in the staff list after refresh. Show active records only in ascending ID order.

**Trace** — As Ops open staff/wallets, archive Cy and refresh the directory.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — A derived query is a repository method whose name describes its predicate. Put archived=false and the ordering into the query. A successful DELETE response says nothing about subsequent list selection.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -21,5 +21,5 @@
 
     public List<Wallet> list() {
-        return wallets.findAll();
+        return wallets.findByArchivedFalseOrderById();
     }
 
```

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
