# 21 · Replay Filter

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

Deduplication suppresses repeat deliveries for a fixed period.

## Ticket

Emit accepted key:time events. Accept the first event per key and any event at least span seconds after that key’s last accepted event.

## Reproduce the failure

Input `5 a:0 a:4 a:5` produced `a:0`. The contract requires `a:0,a:5`.

## Diagnosis and repair

Only accepted deliveries restart the timer. A suppressed retry at 4 cannot block a legitimate delivery at 5 if the first was at 0 and span is five.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean ready(Integer last, Event e, int span) {
-        return last == null || e.time() - last > span;
+        return last == null || e.time() - last >= span;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
             boolean ok = Policy.ready(sent.get(e.key()), e, data.span);
             if (ok) out.add(e.key()+":"+e.time());
-            sent.put(e.key(), e.time());
+            if (ok) sent.put(e.key(), e.time());
         }
         return out.toString();
```

## Verify

Run `java Run.java 21 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
