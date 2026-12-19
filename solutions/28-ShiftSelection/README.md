# 28 · Shift Selection

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

A greedy choice commits to one locally best candidate at each step.

## Ticket

Choose the largest possible number of pairwise nonoverlapping shifts. Return the count.

## Reproduce the failure

Input `0-2 2-5` produced `1`. The contract requires `2`.

## Diagnosis and repair

The earliest finish leaves at least as much time for later work as any competing choice. Sorting by duration can pick a short central shift that blocks two others. Permit adjacent shifts.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static Comparator<Slot> order() {
-        return Comparator.comparingInt(Slot::length);
+        return Comparator.comparingInt(Slot::end);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,5 +5,5 @@
         int end = -1, count = 0;
         for (Slot s : data.slots) {
-            if (s.start() > end) {
+            if (s.start() >= end) {
                 count++;
                 end = s.end();
```

## Verify

Run `java Run.java 28 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
