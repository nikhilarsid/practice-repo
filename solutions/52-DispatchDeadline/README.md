# 52 · Dispatch Deadline

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Waiting time excludes the time spent processing a job.

## Ticket

Run one FIFO worker. Drop a job if it would wait more than k seconds before starting. Rejected jobs consume no time. Output accepted IDs.

## Reproduce the failure

Input `2 a:0:4 b:2:1` produced `a`. The contract requires `a,b`.

## Diagnosis and repair

Allow equality at the deadline. Only an accepted job moves the clock. If a long rejected job delays later requests, their decisions depend on work never performed.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean allowed(Job j, int now, int limit) {
-        return now - j.arrival() < limit;
+        return now - j.arrival() <= limit;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,5 +7,5 @@
             boolean ok = Policy.allowed(j, now, data.k);
             if (ok) out.add(j.id());
-            now = j.finish(now);
+            if (ok) now = j.finish(now);
         }
         return out.toString();
```

## Verify

Run `java Run.java 52 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
