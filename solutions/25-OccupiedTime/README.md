# 25 · Occupied Time

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Union means all time covered by at least one slot.

## Ticket

Return total occupied time. Count overlapping time once.

## Reproduce the failure

Input `2-3 1-8` produced `6`. The contract requires `7`.

## Diagnosis and repair

Sort by start so earlier uncovered time never appears later. Track the furthest end. A nested interval like 2-3 inside 1-8 must leave 8 as the boundary.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static void order(List<Slot> slots) {
-        slots.sort(Comparator.comparingInt(Slot::end));
+        slots.sort(Comparator.comparingInt(Slot::start));
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         for (Slot s : data.slots) {
             total += Math.max(0, s.end() - Math.max(edge, s.start()));
-            edge = s.end();
+            edge = Math.max(edge, s.end());
         }
         return ""+total;
```

## Verify

Run `java Run.java 25 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
