# 30 · Removed payees · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Removed payees

Removed contacts keep appearing. Hide removed rows while retaining their audit record.

**Trace** — Open payees, save cy and remove it. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — A logical removal changes state without deleting history. Exclude REMOVED when reading the owner’s list. Keep the original row so a later operation cannot reactivate it by mistake.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -23,5 +23,5 @@
 
     public List<Entry> list(String user) {
-        return records.list(user, KIND);
+        return records.list(user, KIND).stream().filter(p -> !p.state.equals("REMOVED")).toList();
     }
 
```

### Pinned contact

Marking a saved payee as a favorite does not survive refresh. Persist FAVORITE.

**Trace** — Open payees, save ben and click favorite. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — A state transition must change the managed record. Reassigning ACTIVE simply repeats the starting state. Read the list again so a cosmetic response cannot satisfy the check.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -43,5 +43,5 @@
         require(!row.state.equals("REMOVED"),409,"removed payee");
         switch (action) {
-            case "favorite" -> row.state = "ACTIVE";
+            case "favorite" -> row.state = "FAVORITE";
             case "remove" -> row.state = "REMOVED";
             case "pay" -> {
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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
