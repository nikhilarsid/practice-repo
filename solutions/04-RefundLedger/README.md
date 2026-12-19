# 04 · Refund Ledger

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

Outstanding is the paid amount still held after refunds.

## Ticket

PAY records the first positive payment per ID. REF makes a positive partial refund only if fully covered by that ID. Ignore invalid actions. Return total outstanding and accepted refund count as amount/count.

## Reproduce the failure

Input `PAY:a:8 REF:a:3` produced `3/1`. The contract requires `5/1`.

## Diagnosis and repair

A repeated payment must never refill a partially refunded order. Store even a zero balance after a full refund. Check each refund against the remaining balance, accept equality and count successful operations only.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean covered(int balance, int n) {
-        return n > 0 && balance > n;
+        return n > 0 && balance >= n;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,10 +7,10 @@
             int n = a.units();
             if (a.verb().equals("PAY")) {
-                if (n > 0) funds.put(a.id(), n);
+                if (n > 0) funds.putIfAbsent(a.id(), n);
             }
             else{
                 int left = funds.getOrDefault(a.id(), 0);
                 if (Policy.covered(left, n)) {
-                    funds.put(a.id(), n);
+                    funds.put(a.id(), left - n);
                     count++;
                 }
```

## Verify

Run `java Run.java 04 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
