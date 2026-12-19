# 29 · Conflict Pairs

Booking and capacity · Stretch

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

An unordered pair counts two different row positions once, including identical bookings.

## Ticket

Count all pairs with positive overlap. Avoid scanning every pair. Target O(n log n) time.

## Reproduce the failure

Input `0-2 2-4` produced `1`. The contract requires `0`.

## Diagnosis and repair

At each arrival remove expired bookings from a min heap. Every remaining booking overlaps this one, so add the whole heap size before insertion. Three concurrent bookings contribute 0 plus 1 plus 2.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean ended(int end, Slot next) {
-        return end < next.start();
+        return end <= next.start();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
         for (Slot s : data.slots) {
             while (!ends.isEmpty() && Policy.ended(ends.peek(), s)) ends.remove();
-            conflicts += Math.min(1, ends.size());
+            conflicts += ends.size();
             ends.add(s.end());
         }
```

## Verify

Run `java Run.java 29 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
