# 46 · Batch Capacity

Metrics and reconciliation · Stretch

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A feasible capacity lets all packages ship in at most k nonempty consecutive loads without reordering.

## Ticket

Readings are positive weights. Return the smallest possible capacity. k is between one and the number of packages.

## Reproduce the failure

Input `2 2 3` produced `5`. The contract requires `3`.

## Diagnosis and repair

One package sets a lower bound and the sum is a safe upper bound. Start a new load only when adding would exceed capacity. If a midpoint works with exactly k loads keep it as a candidate.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -4,5 +4,5 @@
         long weight = 0;
         for (int x : d.values) {
-            if (weight + x >= cap) {
+            if (weight + x > cap) {
                 loads++;
                 weight = 0;
@@ -10,5 +10,5 @@
             weight += x;
         }
-        return loads < d.k;
+        return loads <= d.k;
     }
 }
```

## Verify

Run `java Run.java 46 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
