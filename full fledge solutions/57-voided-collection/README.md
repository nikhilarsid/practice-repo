# 57 · Voided collection · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Voided collection

A void invoice accepts new receipts. Reject collection after voiding with 409.

**Trace** — Open invoices, create A for 80, void it and collect 15. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — Voiding cancels the outstanding obligation. The recorded state is VOID. Test that state before applying any receipt to preserve the original amount for audit.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -39,5 +39,5 @@
     public Entry change(String user, long id, String action, long amount) {
         Entry row = records.get(user, KIND, id);
-        require(!row.state.equals("CANCELLED"),409,"void invoice");
+        require(!row.state.equals("VOID"),409,"void invoice");
         require(!row.state.equals("PAID"),409,"settled");
         if (action.equals("void")) {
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

### Partial void

An invoice can be voided after part of it has been collected. Only DUE invoices can be voided.

**Trace** — Open invoices, create P for 90, collect 20 and try void. Refresh after each write.

**Repair in [InvoiceService.java](src/main/java/lab/service/InvoiceService.java)** — A partial receipt leaves a payment history that must be reconciled. Requiring DUE prevents invalidating an invoice after a payment. A check for PAID alone misses partial receipts.

```diff
--- before/InvoiceService.java
+++ after/InvoiceService.java
@@ -42,5 +42,5 @@
         require(!row.state.equals("PAID"),409,"settled");
         if (action.equals("void")) {
-            require(!row.state.equals("PAID"),409,"partial settlement");
+            require(row.state.equals("DUE"),409,"partial settlement");
             row.state = "VOID";
         } else {
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
