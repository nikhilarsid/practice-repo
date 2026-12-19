# 22 · Live Users

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A frequency map counts multiple occurrences of the same key.

## Ticket

After each event emit the number of distinct keys seen in the inclusive time range [time − span, time].

## Reproduce the failure

Input `3 a:0 b:3` produced `1,1`. The contract requires `1,2`.

## Diagnosis and repair

The left endpoint counts. Decrement only the departing occurrence, then remove the key at zero. Evicting a:0 at time 4 leaves a:2 live with span 3.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static void drop(Map<String, Integer> counts, String key) {
-        if (counts.merge(key, -1, Integer::sum) <= 1) counts.remove(key);
+        if (counts.merge(key, -1, Integer::sum) == 0) counts.remove(key);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         StringJoiner out = new StringJoiner(",");
         for (Event e : data.events) {
-            while (!queue.isEmpty() && queue.peek().time() <= e.time() - data.span) Policy.drop(counts, queue.remove().key());
+            while (!queue.isEmpty() && queue.peek().time() < e.time() - data.span) Policy.drop(counts, queue.remove().key());
             queue.add(e);
             counts.merge(e.key(), 1, Integer::sum);
```

## Verify

Run `java Run.java 22 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
