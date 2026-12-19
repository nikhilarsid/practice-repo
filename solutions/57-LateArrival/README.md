# 57 · Late Arrival

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A watermark is a lower bound derived from the latest observed event time.

## Ticket

Treat offset as event time. Reject a row only when it is more than five seconds behind the greatest time already seen for its key. Return the sum of accepted values as a long.

## Reproduce the failure

Input `a:10:1 a:5:3` produced `1`. The contract requires `4`.

## Diagnosis and repair

Compare against a per-key maximum. Replacing it with a late timestamp moves the watermark backward. At 10,6,4 the final time is still below 5. Preserve the exact boundary and widen the accumulator.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean timely(int time, int max) {
-        return time > max - 5;
+        return time >= max - 5;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -3,9 +3,9 @@
         Input data = new Input(request);
         Map<String, Integer> high = new HashMap<>();
-        int total = 0;
+        long total = 0;
         for (Row r : data.rows) {
             int max = high.getOrDefault(r.key(), 0);
             if (Policy.timely(r.offset(), max)) total += r.value();
-            high.put(r.key(), r.offset());
+            high.put(r.key(), Math.max(max, r.offset()));
         }
         return ""+total;
```

## Verify

Run `java Run.java 57 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
