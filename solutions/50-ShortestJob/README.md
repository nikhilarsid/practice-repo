# 50 · Shortest Job

Worker dispatch · Stretch

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Nonpreemptive scheduling means a running job finishes before another starts.

## Ticket

One worker runs at most k jobs. Whenever free, pick the shortest available job, breaking ties by alphabetical ID. If none are available jump to the next arrival. Emit IDs in execution order.

## Reproduce the failure

Input `2 b:0:4 a:0:1` produced `b,a`. The contract requires `a,b`.

## Diagnosis and repair

Enqueue all jobs arriving at the current instant before choosing. Idle time requires a clock jump. Priority compares duration first, then ID so input order cannot settle equal costs.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -2,5 +2,5 @@
     static Queue<Job> ready() {
         return new PriorityQueue<>(Comparator.comparingInt(Job::cost)
-                .thenComparing(Job::id, Comparator.reverseOrder()));
+                .thenComparing(Job::id, Comparator.naturalOrder()));
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
         while (out.size() < data.k && (i < data.jobs.size() || !q.isEmpty())) {
             if (q.isEmpty()) now = Math.max(now, data.jobs.get(i).arrival());
-            while (i < data.jobs.size() && (q.isEmpty() || data.jobs.get(i).arrival() < now)) q.add(data.jobs.get(i++));
+            while (i < data.jobs.size() && (q.isEmpty() || data.jobs.get(i).arrival() <= now)) q.add(data.jobs.get(i++));
             Job next = q.remove();
             now = next.finish(now);
```

## Verify

Run `java Run.java 50 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
