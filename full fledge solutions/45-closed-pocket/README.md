# 45 · Closed pocket · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Closed pocket

The deposit action reopens spending on a closed pocket. Reject subsequent actions with 409.

**Trace** — Open pockets, open Fees with 100, close and try depositing 10. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — The pocket lifecycle contains OPEN and CLOSED. Check OPEN before dispatch so repeated close, deposit and withdrawal cannot affect a closed record.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -40,5 +40,5 @@
         Entry row = records.get(user, KIND, id);
         Wallet account = directory.active(user);
-        require(!row.state.equals("FROZEN"),409,"closed pocket");
+        require(row.state.equals("OPEN"),409,"closed pocket");
         if (action.equals("close")) {
             account.cents += row.cents;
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

### Residual savings

Closing refunds the wallet but the pocket still reports a balance. Set the closed pocket to zero.

**Trace** — Open pockets, open Books with 150, close and check the remaining amount. Refresh after each write.

**Repair in [PocketService.java](src/main/java/lab/service/PocketService.java)** — Refunding moves value between two balances. Add the existing amount to the wallet before clearing the pocket. The order matters because clearing it first loses the refund.

```diff
--- before/PocketService.java
+++ after/PocketService.java
@@ -43,5 +43,5 @@
         if (action.equals("close")) {
             account.cents += row.cents;
-            row.cents = row.cents;
+            row.cents = 0;
             row.state = "CLOSED";
         } else {
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
