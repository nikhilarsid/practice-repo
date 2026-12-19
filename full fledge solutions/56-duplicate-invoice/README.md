# 56 · Duplicate invoice · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

### Mixed case login

A saved uppercase email fails to sign in. Treat email case and outer spaces as insignificant.

**Trace** — Sign out. Replace the email with ANA@lab.test and sign back in using the demo password.

**Repair in [SessionController.java](src/main/java/lab/controller/SessionController.java)** — Normalization makes equivalent inputs identical. Strip spaces and use a locale-independent lowercase conversion before querying stored email. Keep password bytes untouched.

```diff
--- before/SessionController.java
+++ after/SessionController.java
@@ -28,5 +28,5 @@
     public Map<String,String> login(@RequestBody Login form) {
         require(form.email() != null && form.password() != null, 400, "missing credentials");
-        String email = form.email().strip();
+        String email = form.email().strip().toLowerCase(Locale.ROOT);
         var wallet = wallets.findByEmail(email).orElseThrow(() -> new Problem(401, "bad login"));
         require(!wallet.archived && passwords.matches(form.password(), wallet.passwordHash), 401, "bad login");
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
