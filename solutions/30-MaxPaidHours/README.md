# 30 · Max Paid Hours

Booking and capacity · Stretch

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

A prefix optimum is the best result obtainable from the first several sorted rows.

## Ticket

Choose nonoverlapping shifts maximizing total duration. Return paid hours. Adjacent shifts are compatible.

## Reproduce the failure

Input `0-4 4-8` produced `4`. The contract requires `8`.

## Diagnosis and repair

After ordering by end, binary search the count of previous shifts ending no later than this start. The best prefix either skips this shift or adds its duration to the compatible prefix. A fixed previous choice can overlap or lose a long shift.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -4,5 +4,5 @@
         while (lo < hi) {
             int mid = (lo + hi) / 2;
-            if (rows.get(mid).end() < rows.get(i).start()) lo = mid + 1;
+            if (rows.get(mid).end() <= rows.get(i).start()) lo = mid + 1;
             else hi = mid;
         }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
         for (Slot slot : data.slots) {
             int j = Policy.compatible(data.slots, i);
-            best[i + 1] = Math.max(best[j], best[j] + slot.length());
+            best[i + 1] = Math.max(best[i], best[j] + slot.length());
             i++;
         }
```

## Verify

Run `java Run.java 30 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
