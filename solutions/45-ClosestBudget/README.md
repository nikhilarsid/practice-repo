# 45 · Closest Budget

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A pair is two different positions. A tie uses the specified secondary rule.

## Ticket

Return the sum closest to signed int k among all pairs of readings. Prefer the smaller sum on equal distance. At least two readings. Target O(n log n).

## Reproduce the failure

Input `4 2 8` produced `4`. The contract requires `10`.

## Diagnosis and repair

When the sum is too small only increasing the left value can improve it. Compare absolute differences as long to avoid overflow. Equal distances require a smaller candidate. Never pair an index with itself.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static long distance(long sum, int k) {
-        return Math.abs((int)sum - k);
+        return Math.abs(sum - k);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,8 +5,8 @@
         int left = 0, right = data.values.size() - 1;
         long best = (long)data.values.get(0) + data.values.get(right);
-        while (left <= right) {
+        while (left < right) {
             long sum = (long)data.values.get(left) + data.values.get(right);
             long diff = Policy.distance(sum, data.k), old = Policy.distance(best, data.k);
-            if (diff < old || diff == old && sum > best) best = sum;
+            if (diff < old || diff == old && sum < best) best = sum;
             if (sum < data.k) left++;
             else right--;
```

## Verify

Run `java Run.java 45 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
