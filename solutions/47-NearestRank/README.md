# 47 · Nearest Rank

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

The nearest-rank percentile uses the first ordered reading whose cumulative share reaches the requested percentage.

## Ticket

k is an integer percentage from 1 to 100. Sort readings ascending and return the reading at one-based rank ceil(k × count / 100). Count duplicates.

## Reproduce the failure

Input `50 9 2 5` produced `2`. The contract requires `5`.

## Diagnosis and repair

Round the positive numerator upward with 99 before integer division. Convert to a zero-based index after rounding. Dropping duplicate observations changes the distribution, especially when low values repeat.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static int rank(int percent, int n) {
-        return Math.max(1, (percent * n) / 100);
+        return Math.max(1, (percent * n + 99) / 100);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -2,5 +2,5 @@
     static String run(String request) {
         Input data = new Input(request);
-        var ordered = data.values.stream().distinct().sorted().toList();
+        var ordered = data.values.stream().sorted().toList();
         return ""+ordered.get(Policy.rank(data.k, ordered.size()) - 1);
     }
```

## Verify

Run `java Run.java 47 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
