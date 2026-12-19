# 06 · Operator lockout · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
