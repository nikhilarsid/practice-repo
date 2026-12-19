# 53 · Time Slice

Worker dispatch · Stretch

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A quantum is the maximum uninterrupted time per turn. Unfinished jobs rejoin the queue.

## Ticket

All jobs arrive at zero. Give each job up to k seconds per turn in FIFO order. Return IDs in completion order. Total cost is at most 100000.

## Reproduce the failure

Input `2 a:0:4 b:0:1` produced `a,b`. The contract requires `b,a`.

## Diagnosis and repair

A job with exactly zero remaining is done. Send unfinished work to the tail to give shorter jobs a turn. For costs 4 and 1 with quantum 2, the second job completes first.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean finished(int remaining) {
-        return remaining < 0;
+        return remaining <= 0;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -8,5 +8,5 @@
             int left = j.cost() - data.k;
             if (Policy.finished(left)) out.add(j.id());
-            else q.addFirst(new Job(j.id(), 0, Math.max(0, left)));
+            else q.addLast(new Job(j.id(), 0, Math.max(0, left)));
         }
         return out.toString();
```

## Verify

Run `java Run.java 53 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
