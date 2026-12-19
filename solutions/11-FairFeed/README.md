# 11 · Fair Feed

Discovery and ranking · Stretch

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

Round robin means taking one item per active group per pass.

## Ticket

Exclude the group named by key. Visit groups in first appearance order, consuming one ID per group per pass in arrival order. Stop at limit or exhaustion.

## Reproduce the failure

Input `x 2 a:g:1 b:g:2 c:h:1` produced `b,c`. The contract requires `a,c`.

## Diagnosis and repair

The queue must remove the oldest ID. A full pass without progress signals exhaustion. Check the cap inside the pass because a final pass may need only one item.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static String take(Deque<String> q) {
-        return q.removeLast();
+        return q.removeFirst();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -10,5 +10,5 @@
             int before = out.size();
             for (var q : groups.values()) {
-                if (!q.isEmpty() ) out.add(Policy.take(q));
+                if (!q.isEmpty() && out.size() < data.limit) out.add(Policy.take(q));
             }
             if (before == out.size()) break;
```

## Verify

Run `java Run.java 11 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
