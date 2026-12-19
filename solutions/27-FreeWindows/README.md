# 27 · Free Windows

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Clipping means restricting a slot to the portion inside another interval.

## Ticket

The first slot is the working day. Return all maximal free slots inside it after subtracting remaining bookings. Format as comma-separated start-end pairs in time order.

## Reproduce the failure

Input `1-9 2-8 3-4` produced `1-2,4-9`. The contract requires `1-2,8-9`.

## Diagnosis and repair

Bound each gap by the day end. Ignore bookings wholly outside. Keep the cursor at the maximum covered end so a nested booking cannot create phantom availability. Emit the final gap once.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static int advance(int cursor, Slot s) {
-        return s.end();
+        return Math.max(cursor, s.end());
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -8,5 +8,5 @@
         for (Slot s : data.slots) {
             if (s.end() <= day.start()) continue;
-            int stop = s.start();
+            int stop = Math.min(day.end(), s.start());
             if (cursor < stop) out.add(cursor+"-"+stop);
             cursor = Policy.advance(cursor, s);
```

## Verify

Run `java Run.java 27 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
