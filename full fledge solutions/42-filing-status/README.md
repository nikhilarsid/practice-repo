# 42 · Filing status · Review

## Terms first

**JWT** means JSON Web Token. Signing in returns a short-lived bearer token. A principal is the identity Spring derives from it. A role specifies which operations that identity may use.

**MockMvc** drives the Spring MVC request pipeline inside a test, including security filters, controllers and JSON conversion. **JPA** maps Java objects to database records. **H2** is the in-memory database used here. Committing a transaction makes writes visible to a later request.

**Regression** means a previously working behavior stops working after a change. A passing test protects one of those behaviors while you fix the others.

## Walkthrough

Start with a failed assertion. Follow the caller from the security filter through the mapped controller, check how the service selects or changes data, and compare the next read with the response. A single defect can affect several tests.

### Filing status

Submitting a draft leaves it OPEN after a reload. The recorded state must become FILED.

**Trace** — Open claims, open Ticket with 300 and submit. Refresh after each write.

**Repair in [ClaimService.java](src/main/java/lab/service/ClaimService.java)** — Submission changes the phase from an editable draft to a filed record. Set FILED on the managed entity. Read the collection after commit rather than trusting the submission response.

```diff
--- before/ClaimService.java
+++ after/ClaimService.java
@@ -46,5 +46,5 @@
                 row.cents = amount;
             }
-            case "submit" -> row.state = "OPEN";
+            case "submit" -> row.state = "FILED";
             case "withdraw" -> row.state = "WITHDRAWN";
             default -> throw new Problem(400,"unknown action");
```

### Timeline order

The oldest rows appear first. Sort by date descending then by movement ID descending.

**Trace** — Use January 8 through January 25, 2026. Compare the taxi and book rows.

**Repair in [Statements.java](src/main/java/lab/service/Statements.java)** — A tie-breaker makes order deterministic when dates match. Reverse the entire chained comparator so both date and ID descend. Include two different dates in the test.

```diff
--- before/Statements.java
+++ after/Statements.java
@@ -25,5 +25,5 @@
             .filter(m -> !m.posted.isBefore(start))
             .filter(m -> !m.posted.isAfter(end))
-            .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id))
+            .sorted(Comparator.comparing((Movement m) -> m.posted).thenComparing(m -> m.id).reversed())
             .toList();
     }
```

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

## Verify

Run `mvn test` in this solution directory. The [test suite](src/test/java/lab/AcceptanceTest.java) is identical to the exercise. Each case creates fresh data and authenticates with the application. Compare the two source trees after you have attempted your own fix. The snippets above isolate one change at a time.
