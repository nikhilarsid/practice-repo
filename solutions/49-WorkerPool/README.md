# 49 · Worker Pool

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A worker processes one job at a time. Its availability is the first time it can begin another.

## Ticket

Start k workers numbered 0 through k−1 at time zero. Assign jobs in input order to the worker with earliest availability, breaking ties by lower worker number, even after idle periods. Return worker:finish pairs.

## Reproduce the failure

Input `2 a:0:3 b:0:2 c:1:4` produced `1:3,0:2,0:6`. The contract requires `0:3,1:2,1:6`.

## Diagnosis and repair

A min heap selects the earliest finish with numeric worker ID as the secondary key. Include the arrival lower bound when advancing time. A worker free at 2 cannot begin a job arriving at 9 before 9.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -4,5 +4,5 @@
 
     static Comparator<Worker> order() {
-        return Comparator.comparingInt(Worker::free).thenComparingInt(w -> -w.id());
+        return Comparator.comparingInt(Worker::free).thenComparingInt(w -> w.id());
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -8,5 +8,5 @@
         for (Job job : data.jobs) {
             var w = pool.remove();
-            int next = w.free() + job.cost();
+            int next = job.finish(w.free());
             pool.add(new Policy.Worker(w.id(), next));
             out.add(w.id()+":"+next);
```

## Verify

Run `java Run.java 49 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
