# 13 · Archive Walk

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A descendant is reachable by following one or more outgoing edges.

## Ticket

List all distinct descendants of start except start and end. End is a blocked folder. Never walk through it. If start is blocked return empty. Sort alphabetically with commas.

## Reproduce the failure

Input `a z` produced `a`. The contract requires `(empty)`.

## Diagnosis and repair

Check the blocked name without changing its case. Mark each node visited before expanding it to cut cycles. Remove the root after traversal so a back edge cannot reinsert it. Sorting also makes different edge orders agree.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean blocked(String node, Input data) {
-        return node.equals(data.end.toUpperCase(Locale.ROOT));
+        return node.equals(data.end);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -10,5 +10,5 @@
             todo.addAll(data.graph.get(u));
         }
-        seen.remove(data.end);
+        seen.remove(data.start);
         return String.join(",", seen);
     }
```

## Verify

Run `java Run.java 13 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
