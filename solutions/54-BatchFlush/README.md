# 54 · Batch Flush

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A flush seals the current batch. A sealed batch cannot receive later jobs.

## Ticket

Group consecutive jobs up to total cost k. A job larger than k ships alone. Return each batch as IDs joined by plus signs, with commas between batches.

## Reproduce the failure

Input `5 a:0:2 b:1:3` produced `a,b`. The contract requires `a+b`.

## Diagnosis and repair

Do not flush on an exact fit. Flush before an overflow and reset the accumulated cost to zero. Otherwise the previous batch can force another premature split. The final nonempty group must also be emitted.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean overflow(int total, Job next, int k) {
-        return total + next.cost() >= k;
+        return total + next.cost() > k;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -9,4 +9,5 @@
                 out.add(String.join("+", batch));
                 batch.clear();
+                total = 0;
             }
             batch.add(job.id());
```

## Verify

Run `java Run.java 54 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
