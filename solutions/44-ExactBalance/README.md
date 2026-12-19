# 44 · Exact Balance

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A prefix sum is the total through a position. Two prefix sums differ by the intervening segment total.

## Ticket

Count nonempty contiguous segments totaling k, including overlapping ones. k is a signed int. Target linear expected time.

## Reproduce the failure

Input `3 1 2` produced `0`. The contract requires `1`.

## Diagnosis and repair

Seed the empty prefix once to find matches starting at index zero. For a current total S, each earlier S − k is a different start. Count before recording S to exclude empty matches when k is zero.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static long needed(long sum, int k) {
-        return sum + k;
+        return sum - k;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -3,10 +3,10 @@
         Input data = new Input(request);
         Map<Long, Integer> frequency = new HashMap<>();
-        frequency.put(0L, 0);
+        frequency.put(0L, 1);
         long sum = 0, count = 0;
         for (int x : data.values) {
             sum += x;
             count += frequency.getOrDefault(Policy.needed(sum, data.k), 0);
-            frequency.put(sum, 1);
+            frequency.merge(sum, 1, Integer::sum);
         }
         return ""+count;
```

## Verify

Run `java Run.java 44 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
