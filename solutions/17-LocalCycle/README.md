# 17 · Local Cycle

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A back edge returns to a node on the current recursion path.

## Ticket

Return YES if a directed cycle is reachable from start, otherwise NO. End is just another node.

## Reproduce the failure

Input `a z z>z` produced `YES`. The contract requires `NO`.

## Diagnosis and repair

A completed node can be shared by two branches in a diamond. Only an active node indicates a cycle. Remove each node from the path on return. Check only the component reachable from the requested root.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -7,5 +7,5 @@
             if (cycle(v, d, path, done)) return true;
         }
-        path.remove(d.end);
+        path.remove(u);
         return false;
     }
--- starter/Service.java
+++ fixed/Service.java
@@ -3,5 +3,5 @@
         Input data = new Input(request);
         Set<String> visited = new HashSet<>();
-        for (String root : data.graph.keySet()) {
+        for (String root : List.of(data.start)) {
             if (Policy.cycle(root, data, new HashSet<>(), visited)) return "YES";
         }
```

## Verify

Run `java Run.java 17 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
