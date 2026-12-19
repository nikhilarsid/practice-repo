# 51 · Queue Limit

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Capacity includes the running job and all waiting jobs.

## Ticket

A single FIFO worker admits at most k unfinished jobs at once. Release completed jobs before testing each arrival. Output rejected IDs only.

## Reproduce the failure

Input `1 a:0:3 b:3:2` produced `b`. The contract requires `(empty)`.

## Diagnosis and repair

The tail finish determines when the next accepted job can begin. Starting every job at arrival simulates parallel workers. Remove all completions at or before arrival before checking capacity.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static void release(Deque<Integer> finishes, int now) {
-        while (!finishes.isEmpty() && finishes.peek() < now) finishes.remove();
+        while (!finishes.isEmpty() && finishes.peek() <= now) finishes.remove();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
             Policy.release(finishes, job.arrival());
             if (finishes.size() == data.k) out.add(job.id());
-            else finishes.add(job.finish(0));
+            else finishes.add(job.finish(finishes.isEmpty() ? 0 : finishes.getLast()));
         }
         return out.toString();
```

## Verify

Run `java Run.java 51 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
