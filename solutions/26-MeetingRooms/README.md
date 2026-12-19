# 26 · Meeting Rooms

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Peak concurrency is the largest number of simultaneous bookings.

## Ticket

Return the minimum number of rooms needed to host all bookings. A room can be reused immediately at checkout.

## Reproduce the failure

Input `1-2 2-4` produced `2`. The contract requires `1`.

## Diagnosis and repair

Sort arrivals before simulating. The heap exposes the earliest departure. Free all rooms ending at or before the new start. The largest live heap size is both necessary and sufficient.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean free(int departure, int start) {
-        return departure < start;
+        return departure <= start;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -4,5 +4,5 @@
         PriorityQueue<Integer> ends = new PriorityQueue<>();
         int peak = 0;
-        data.slots.sort(Comparator.comparingInt(Slot::end));
+        data.slots.sort(Comparator.comparingInt(Slot::start));
         for (Slot s : data.slots) {
             while (!ends.isEmpty() && Policy.free(ends.peek(), s.start())) ends.remove();
```

## Verify

Run `java Run.java 26 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
