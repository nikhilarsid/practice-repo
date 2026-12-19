# 60 · Rebuild Balances

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

Replay means applying retained events in offset order. A running balance is the total after each event.

## Ticket

Use only the first arrival for each key and offset. Replay each key independently in increasing offset order, skipping gaps. Start at zero. Ignore debits that would make the balance negative. Return sorted key:balance pairs including zero balances.

## Reproduce the failure

Input `a:1:-2 a:0:5` produced `a:5`. The contract requires `a:3`.

## Diagnosis and repair

First deduplicate before applying any debits. Sorting by offset can change whether funds are available. Reject an overdraft by preserving the old balance, since clamping to zero would partially apply the debit. Use long for accumulated credits.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static long apply(long balance, int delta) {
-        return Math.max(0, balance + delta);
+        return balance + delta < 0 ? balance : balance + delta;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -4,5 +4,5 @@
         Map<String, Map<Integer, Integer>> groups = new TreeMap<>();
         for (Row r : data.rows) {
-            groups.computeIfAbsent(r.key(), k -> new LinkedHashMap<>()).put(r.offset(), r.value());
+            groups.computeIfAbsent(r.key(), k -> new TreeMap<>()).putIfAbsent(r.offset(), r.value());
         }
         StringJoiner out = new StringJoiner(",");
```

## Verify

Run `java Run.java 60 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
