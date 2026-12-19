# 43 · Rolling Peak

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A monotonic deque stores candidate indices in decreasing order of their readings.

## Ticket

For each consecutive window of k readings output its maximum, separated by commas. Use linear time. k is between one and the stream length.

## Reproduce the failure

Input `3 1 3 2` produced `1`. The contract requires `3`.

## Diagnosis and repair

Remove expired indices including i − k. The first full window ends at k − 1. A smaller older value overtaken by a larger arrival can never be maximal again before it expires.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean expired(int index, int now, int width) {
-        return index < now - width;
+        return index <= now - width;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
         for (int n : data.values) {
             while (!q.isEmpty() && Policy.expired(q.peek(), i, data.k)) q.remove();
-            while (!q.isEmpty() && data.values.get(q.getLast()) >= n) q.removeLast();
+            while (!q.isEmpty() && data.values.get(q.getLast()) <= n) q.removeLast();
             q.add(i);
             if (i >= data.k - 1) out.add(""+data.values.get(q.peek()));
```

## Verify

Run `java Run.java 43 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
