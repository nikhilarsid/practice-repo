# 18 · Shortest Routes

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Two routes are distinct when their sequences of nodes differ.

## Ticket

Count shortest directed routes from start to end modulo 1000000007. Count the empty route once when start equals end.

## Reproduce the failure

Input `a a a>a` produced `2`. The contract requires `1`.

## Diagnosis and repair

BFS finishes the preceding layer before expanding the next one. Sum contributions only from that layer. A duplicate edge is still the same route, so deduplicate neighbors before accumulating.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static Collection<String> neighbors(List<String> rows) {
-        return rows;
+        return new LinkedHashSet<>(rows);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -13,5 +13,5 @@
             for (String v : Policy.neighbors(data.graph.get(u))) {
                 if (depth.putIfAbsent(v, next) == null) q.add(v);
-                if (depth.get(v) <= next) ways.merge(v, ways.get(u), (a, b) -> (a + b) % 1000000007);
+                if (depth.get(v) == next) ways.merge(v, ways.get(u), (a, b) -> (a + b) % 1000000007);
             }
         }
```

## Verify

Run `java Run.java 18 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
