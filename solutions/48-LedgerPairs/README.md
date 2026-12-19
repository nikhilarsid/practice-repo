# 48 · Ledger Pairs

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A complement is the amount needed to reach a target.

## Ticket

Count unordered pairs of distinct positions that sum to signed int k. Repeated amounts are separate transactions. Target linear expected time.

## Reproduce the failure

Input `4 2` produced `1`. The contract requires `0`.

## Diagnosis and repair

Each current transaction pairs with every prior complement. Add its frequency before recording the new value to avoid self-pairing. For four equal eligible amounts the contributions are 0, 1, 2 and 3.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static long complements(Map<Long, Integer> seen, long need) {
-        return seen.containsKey(need) ? 1 : 0;
+        return seen.getOrDefault(need, 0);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,6 +5,6 @@
         long pairs = 0;
         for (long x : data.values) {
+            pairs += Policy.complements(seen, (long)data.k - x);
             seen.merge(x, 1, Integer::sum);
-            pairs += Policy.complements(seen, (long)data.k - x);
         }
         return ""+pairs;
```

## Verify

Run `java Run.java 48 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
