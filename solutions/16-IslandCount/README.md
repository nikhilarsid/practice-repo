# 16 · Island Count

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A weak component is a maximal group connected when edge direction is ignored.

## Ticket

Count weak components including isolated nodes.

## Reproduce the failure

Input `a b` produced `0`. The contract requires `2`.

## Diagnosis and repair

For b>a the first alphabetical node a also needs a route back to b. Add reverse links to a separate adjacency snapshot. Count a seed only when the traversal has not already reached it.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -3,5 +3,5 @@
         Map<String, Set<String>> m = new TreeMap<>();
         d.graph.forEach((u, vs) -> m.put(u, new HashSet<>(vs)));
-        d.graph.forEach((u, vs) -> vs.forEach(v -> m.get(u).add(v)));
+        d.graph.forEach((u, vs) -> vs.forEach(v -> m.get(v).add(u)));
         return m;
     }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         int count = 0;
         for (String root : links.keySet()) {
-            if (links.get(root).isEmpty()) continue;
+            if (seen.contains(root)) continue;
             count++;
             Deque<String> q = new ArrayDeque<>();
```

## Verify

Run `java Run.java 16 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
