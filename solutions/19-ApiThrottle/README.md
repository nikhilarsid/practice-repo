# 19 · Api Throttle

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A sliding window moves with each request. Its left endpoint is excluded.

## Ticket

Allow at most two accepted events per key in (time − span, time]. Emit Y or N per request without separators.

## Reproduce the failure

Input `5 a:0 a:1 a:5` produced `YYN`. The contract requires `YYY`.

## Diagnosis and repair

Evict timestamps exactly at the cutoff. Keep independent queues. Recording denied attempts extends the block incorrectly. At times 0,1,2,5 with span 5 the last event can use the expired slot.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static void expire(Deque<Integer> q, int cutoff) {
-        while (!q.isEmpty() && q.peek() < cutoff) q.remove();
+        while (!q.isEmpty() && q.peek() <= cutoff) q.remove();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,9 +5,9 @@
         StringBuilder out = new StringBuilder();
         for (Event e : data.events) {
-            var q = windows.computeIfAbsent("all", k -> new ArrayDeque<>());
+            var q = windows.computeIfAbsent(e.key(), k -> new ArrayDeque<>());
             Policy.expire(q, e.time() - data.span);
             boolean ok = q.size() < 2;
             out.append(ok ? "Y" : "N");
-            q.add(e.time());
+            if (ok) q.add(e.time());
         }
         return out.toString();
```

## Verify

Run `java Run.java 19 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
