# 38 · Repeated dispute · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Withdrawn claim

A withdrawn claim can still be filed. Reject all further actions with 409.

**Trace** — Open claims, open R with 90, withdraw it and submit. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — WITHDRAWN is the terminal state written by this workflow. Checking an unused CLOSED value leaves the guard ineffective. Compare to the state the withdrawal actually stores.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -39,5 +39,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.state.equals("CLOSED"),409,"withdrawn");
+        require(!row.state.equals("WITHDRAWN"),409,"withdrawn");
         switch (action) {
             case "amend" -> {
```

### Duplicate invoice

Reference matching changes with capitalization. Return 409 for an existing reference in any case.

**Trace** — Open invoices, create Inv7 for 500, then inv7 for 200. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — A business key identifies one invoice within an owner’s collection. Compare the reference ignoring case after trimming. Preserve original spelling in the response.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -32,5 +32,5 @@
         require(amount > 0,400,"positive invoice required");
         for (Entry existing : list(user)) {
-            require(!existing.label.equals(label),409,"duplicate invoice");
+            require(!existing.label.equalsIgnoreCase(label),409,"duplicate invoice");
         }
         return records.insert(user, KIND, label, "DUE", amount);
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
