# 20 · Session Count

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A session groups consecutive actions by the same user until an inactivity gap.

## Ticket

Return the total sessions across all keys. Start another session when time since that key’s most recent event exceeds span.

## Reproduce the failure

Input `3 a:0 a:3` produced `2`. The contract requires `1`.

## Diagnosis and repair

Exactly span seconds of inactivity is still allowed. Refresh the timestamp on every action. With span 3 the chain 0,2,4 stays connected even though its total duration is four.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean fresh(Integer last, int now, int span) {
-        return last == null || now - last >= span;
+        return last == null || now - last > span;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         for (Event e : data.events) {
             if (Policy.fresh(last.get(e.key()), e.time(), data.span)) total++;
-            last.putIfAbsent(e.key(), e.time());
+            last.put(e.key(), e.time());
         }
         return ""+total;
```

## Verify

Run `java Run.java 20 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
