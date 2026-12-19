# 12 · Review Threshold

Discovery and ranking · Stretch

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A mean is the sum divided by the count. A threshold is an inclusive lower bound.

## Ticket

Key is a numeric minimum mean. Limit is the minimum number of reviews. Aggregate all rows by ID across groups. Return qualifying IDs alphabetically.

## Reproduce the failure

Input `3 1 a:x:3` produced `(empty)`. The contract requires `a`.

## Diagnosis and repair

Use sum ≥ threshold × count. This avoids truncation toward zero for negative means. Compare the review count inclusively. Two reviews of −1 and 0 fail a zero threshold.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean qualifies(long[] stats, int floor, int size) {
-        return stats[1] > size && stats[0] / stats[1] >= floor;
+        return stats[1] >= size && stats[0] >= floor * stats[1];
     }
 }
```

## Verify

Run `java Run.java 12 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
