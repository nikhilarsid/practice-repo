# 15 · Build Order

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Indegree counts incoming dependencies. A cycle prevents a full build.

## Ticket

Each A>B requires A before B. Return all nodes in a comma-separated build order. Always choose the alphabetically smallest ready node. Return CYCLE if no complete ordering exists.

## Reproduce the failure

Input `a z a>b` produced `CYCLE`. The contract requires `a,b,z`.

## Diagnosis and repair

Initialize all indegrees to zero and count incoming edges at their destination. Every processed edge removes one requirement. Use a min heap at every selection, including when a newly ready node precedes an older one.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static Queue<String> queue() {
-        return new ArrayDeque<>();
+        return new PriorityQueue<>();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -4,5 +4,5 @@
         Map<String, Integer> counts = new TreeMap<>();
         data.graph.keySet().forEach(k -> counts.put(k, 0));
-        data.graph.forEach((u, list) -> list.forEach(v -> counts.merge(u, 1, Integer::sum)));
+        data.graph.forEach((u, list) -> list.forEach(v -> counts.merge(v, 1, Integer::sum)));
         var ready = Policy.queue();
         counts.forEach((k, n) -> {
```

## Verify

Run `java Run.java 15 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
