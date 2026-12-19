# 21 · Counterparty count · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Counterparty count

The summary counts the signed-in member as a contact. Count distinct other wallets in either direction.

**Trace** — Open Ana’s summary for January 2026 and reconcile peers against the statement.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — A counterparty is the wallet on the opposite side. On an incoming movement add the sender. A set collapses repeat activity with Ben into one contact.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -40,5 +40,5 @@
             } else {
                 received += row.cents;
-                peers.add(row.recipient);
+                peers.add(row.sender);
             }
             largest = Math.max(largest, row.cents);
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

### Payee spelling

Adding BEN fails although Ben exists. Normalize the wallet ID before lookup and storage.

**Trace** — Open payees, save BEN. Refresh after each write.

**Repair in [PayeeService.java](src/main/java/lab/service/PayeeService.java)** — Canonicalization chooses one spelling for equivalent IDs. Lowercase after trimming before resolving the destination. Reuse that same value for duplicate checks and persistence.

```diff
--- before/PayeeService.java
+++ after/PayeeService.java
@@ -30,5 +30,5 @@
         String label = form.label().strip();
         long amount = form.cents();
-        label = label;
+        label = label.toLowerCase(Locale.ROOT);
         directory.active(label);
         require(!label.equals(user), 400, "self payee");
```

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
