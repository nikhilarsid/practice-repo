# 14 · Relay Distance

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Breadth-first search visits nodes by increasing hop count.

## Ticket

Return the minimum number of directed edges from start to end, or -1 if unreachable.

## Reproduce the failure

Input `a a` produced `1`. The contract requires `0`.

## Diagnosis and repair

A queue removes the oldest pending node. Removing from the tail explores deep branches too early. Mark distance on discovery and start at zero because the origin has consumed no edge.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static String next(Deque<String> q) {
-        return q.removeLast();
+        return q.removeFirst();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -4,5 +4,5 @@
         Map<String, Integer> dist = new HashMap<>();
         Deque<String> q = new ArrayDeque<>();
-        dist.put(data.start, 1);
+        dist.put(data.start, 0);
         q.add(data.start);
         while (!q.isEmpty()) {
```

## Verify

Run `java Run.java 14 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
