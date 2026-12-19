# 01 · Staff routes · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Staff routes

Members can reach the staff directory and other staff screens. Only staff may read the directory, individual wallets and another wallet’s statement.

**Trace** — Open staff/wallets as Ana, then repeat as Ops. As Ops, select Ben’s statement. Check the response code as well as the rows.

**Repair in [WebSecurity.java](src/main/java/lab/security/WebSecurity.java)** — A scope is a permission carried by a token. Spring adds SCOPE_ when turning it into an authority. Match the STAFF authority on the whole staff route family before the general authenticated rule. Test both roles to catch blanket denial.

```diff
--- before/WebSecurity.java
+++ after/WebSecurity.java
@@ -40,5 +40,5 @@
             .authorizeHttpRequests(rules -> rules
                 .requestMatchers("/api/session", "/error").permitAll()
-                .requestMatchers("/api/staff/**").authenticated()
+                .requestMatchers("/api/staff/**").hasAuthority("SCOPE_STAFF")
                 .anyRequest().authenticated())
             .oauth2ResourceServer(o -> o.jwt(j -> {})
```

### Unrelated activity

Ana sees the tea payment between Cy and Ben. Show only movements where the requested wallet is sender or recipient.

**Trace** — Open Ana’s January statement and inspect the sender and recipient of every row.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — An ownership predicate restricts rows before date filtering. Use the same trusted wallet ID on both sides of the OR. Filtering only outgoing payments loses incoming credits. A date range alone cannot establish ownership.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -22,5 +22,5 @@
         LocalDate end = LocalDate.parse(to);
         require(!end.isBefore(start), 400, "reversed range");
-        return journal.findAll().stream()
+        return journal.findBySenderOrRecipient(owner, owner).stream()
             .filter(m -> !m.posted.isBefore(start))
             .filter(m -> !m.posted.isAfter(end))
```

### Phantom closure

The closure response looks correct but a fresh lookup still finds the wallet. Keep the row, flag and timestamp, and make active detail return 404.

**Trace** — As Ops archive Cy. Refresh and check whether GET /api/staff/wallets/cy still succeeds.

**Repair in [Directory.java](src/main/java/lab/service/Directory.java)** — Dirty checking writes changes made to a managed entity at transaction commit. A read-only transaction can skip that work. Use a writable transaction and confirm both the retained database row and the new API response.

```diff
--- before/Directory.java
+++ after/Directory.java
@@ -24,5 +24,5 @@
     }
 
-    @Transactional(readOnly = true)
+    @Transactional
     public Wallet archive(String actor, String id) {
         Wallet wallet = active(id);
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
